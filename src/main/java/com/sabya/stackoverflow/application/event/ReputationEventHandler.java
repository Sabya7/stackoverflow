package com.sabya.stackoverflow.application.event;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.domain.event.AnswerAcceptedEvent;
import com.sabya.stackoverflow.domain.event.VoteCastEvent;
import com.sabya.stackoverflow.domain.reputation.UserReputation;
import com.sabya.stackoverflow.infrastructure.persistence.entity.UserReputationEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.UserReputationJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.mapper.UserReputationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReputationEventHandler {

    private final UserReputationJpaRepository reputationRepository;
    private final UserReputationMapper reputationMapper;

    @EventListener
    @Async("eventTaskExecutor")
    public void handleVoteCast(VoteCastEvent event) {
        try {
            log.debug("Updating reputation for vote: postId={}, voteType={}", event.getPostId(), event.getVoteType());

            int points = calculateReputationPoints(event.getVoteType(), event.getPostType());

            updateReputation(event.getPostAuthorId(), points);

            log.debug("Updated reputation for user: {} by {} points", event.getPostAuthorId(), points);
        } catch (Exception e) {
            log.error("Failed to update reputation for vote", e);
        }
    }

    @EventListener
    @Async("eventTaskExecutor")
    public void handleAnswerAccepted(AnswerAcceptedEvent event) {
        try {
            log.debug("Updating reputation for accepted answer: answerId={}", event.getAnswerId());

            updateReputation(event.getAnswerAuthorId(), 15);

            log.debug("Updated reputation for user: {} by 15 points (accepted answer)", event.getAnswerAuthorId());
        } catch (Exception e) {
            log.error("Failed to update reputation for accepted answer", e);
        }
    }

    private int calculateReputationPoints(com.sabya.stackoverflow.domain.interaction.VoteType voteType, PostType postType) {
        if (voteType == com.sabya.stackoverflow.domain.interaction.VoteType.UPVOTE) {
            return postType == PostType.QUESTION ? 5 : 10;
        } else {
            return -2;
        }
    }

    private void updateReputation(Long userId, int points) {
        Optional<UserReputationEntity> existing = reputationRepository.findByUserId(userId);

        if (existing.isPresent()) {
            UserReputationEntity entity = existing.get();
            UserReputation reputation = reputationMapper.toDomain(entity);
            reputation.addPoints(points);
            UserReputationEntity updated = reputationMapper.toEntity(reputation);
            reputationRepository.save(updated);
        } else {
            UserReputation reputation = UserReputation.create(userId);
            reputation.addPoints(points);
            UserReputationEntity entity = reputationMapper.toEntity(reputation);
            reputationRepository.save(entity);
        }
    }
}