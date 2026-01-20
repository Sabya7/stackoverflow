package com.sabya.stackoverflow.application.event;


import com.sabya.stackoverflow.domain.event.AnswerPostedEvent;
import com.sabya.stackoverflow.domain.event.QuestionCreatedEvent;
import com.sabya.stackoverflow.domain.event.VoteCastEvent;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import com.sabya.stackoverflow.infrastructure.search.elasticsearch.QuestionDocument;
import com.sabya.stackoverflow.infrastructure.search.elasticsearch.QuestionSearchRepository;
import com.sabya.stackoverflow.infrastructure.search.mapper.QuestionSearchMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class SearchIndexEventHandler {

    private final QuestionSearchRepository searchRepository;
    private final QuestionSearchMapper searchMapper;
    private final AnswerJpaRepository answerRepository;

    @EventListener
    @Async("eventTaskExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleQuestionCreated(QuestionCreatedEvent event) {
        try {
            log.debug("Indexing question: {}", event.getQuestionId());

            Long answerCount = answerRepository.countByQuestionId(event.getQuestionId());

            QuestionDocument document = QuestionDocument.builder()
                    .id(event.getQuestionId())
                    .title(event.getTitle())
                    .body(event.getBody())
                    .authorId(event.getAuthorId())
                    .tags(event.getTags())
                    .score(0)
                    .viewCount(0)
                    .answerCount(answerCount.intValue())
                    .hasAcceptedAnswer(false)
                    .createdAt(event.getOccurredOn())
                    .lastActivityAt(event.getOccurredOn())
                    .build();

            searchRepository.save(document);
            log.debug("Successfully indexed question: {}", event.getQuestionId());
        } catch (Exception e) {
            log.error("Failed to index question: {}", event.getQuestionId(), e);
        }
    }

    @EventListener
    @Async("eventTaskExecutor")
    public void handleVoteCast(VoteCastEvent event) {
        try {
            log.debug("Updating score in search index for post: {}", event.getPostId());

            searchRepository.findById(event.getPostId())
                    .ifPresent(document -> {
                        document.setScore(event.getNewScore());
                        searchRepository.save(document);
                        log.debug("Updated score for post: {}", event.getPostId());
                    });
        } catch (Exception e) {
            log.error("Failed to update score in search index for post: {}", event.getPostId(), e);
        }
    }

    @EventListener
    @Async("eventTaskExecutor")
    public void handleAnswerPosted(AnswerPostedEvent event) {
        try {
            log.debug("Updating answer count in search index for question: {}", event.getQuestionId());

            searchRepository.findById(event.getQuestionId())
                    .ifPresent(document -> {
                        Long answerCount = answerRepository.countByQuestionId(event.getQuestionId());
                        document.setAnswerCount(answerCount.intValue());
                        document.setLastActivityAt(event.getOccurredOn());
                        searchRepository.save(document);
                        log.debug("Updated answer count for question: {}", event.getQuestionId());
                    });
        } catch (Exception e) {
            log.error("Failed to update answer count in search index for question: {}", event.getQuestionId(), e);
        }
    }
}