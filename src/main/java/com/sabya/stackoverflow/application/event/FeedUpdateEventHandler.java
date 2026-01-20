package com.sabya.stackoverflow.application.event;

import com.sabya.stackoverflow.domain.event.AnswerPostedEvent;
import com.sabya.stackoverflow.domain.event.QuestionCreatedEvent;
import com.sabya.stackoverflow.domain.event.VoteCastEvent;
import com.sabya.stackoverflow.infrastructure.cache.HotQuestionCache;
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
public class FeedUpdateEventHandler {

    private final HotQuestionCache hotQuestionCache;

    @EventListener
    @Async("eventTaskExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleQuestionCreated(QuestionCreatedEvent event) {
        try {
            log.debug("Invalidating hot feed cache for new question: {}", event.getQuestionId());
            hotQuestionCache.invalidate();
        } catch (Exception e) {
            log.error("Failed to invalidate hot feed cache", e);
        }
    }

    @EventListener
    @Async("eventTaskExecutor")
    public void handleVoteCast(VoteCastEvent event) {
        try {
            log.debug("Invalidating hot feed cache after vote: {}", event.getPostId());
            hotQuestionCache.invalidate();
        } catch (Exception e) {
            log.error("Failed to invalidate hot feed cache after vote", e);
        }
    }

    @EventListener
    @Async("eventTaskExecutor")
    public void handleAnswerPosted(AnswerPostedEvent event) {
        try {
            log.debug("Invalidating hot feed cache after answer: {}", event.getQuestionId());
            hotQuestionCache.invalidate();
        } catch (Exception e) {
            log.error("Failed to invalidate hot feed cache after answer", e);
        }
    }
}