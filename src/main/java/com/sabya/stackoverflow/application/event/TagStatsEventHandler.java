package com.sabya.stackoverflow.application.event;

import com.sabya.stackoverflow.domain.event.QuestionCreatedEvent;
import com.sabya.stackoverflow.infrastructure.cache.TagCache;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.TagJpaRepository;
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
public class TagStatsEventHandler {

    private final TagJpaRepository tagRepository;
    private final TagCache tagCache;

    @EventListener
    @Async("eventTaskExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleQuestionCreated(QuestionCreatedEvent event) {
        try {
            log.debug("Updating tag statistics for question: {}", event.getQuestionId());

            for (String tagName : event.getTags()) {
                tagRepository.findByName(tagName)
                        .ifPresentOrElse(
                                tag -> {
                                    tag.setUsageCount(tag.getUsageCount() + 1);
                                    tagRepository.save(tag);
                                    log.debug("Incremented usage count for tag: {}", tagName);
                                },
                                () -> log.warn("Tag not found: {}", tagName)
                        );
            }

            tagCache.invalidateAllTags();
            tagCache.invalidatePopularTags();

            log.debug("Updated tag statistics for question: {}", event.getQuestionId());
        } catch (Exception e) {
            log.error("Failed to update tag statistics for question: {}", event.getQuestionId(), e);
        }
    }
}