package com.sabya.stackoverflow.application.command.vote;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.domain.event.VoteCastEvent;
import com.sabya.stackoverflow.domain.interaction.Vote;
import com.sabya.stackoverflow.domain.interaction.VoteType;
import com.sabya.stackoverflow.infrastructure.event.DomainEventPublisher;
import com.sabya.stackoverflow.infrastructure.persistence.entity.VoteEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.VoteJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.mapper.VoteMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VoteCommandService {

    private final VoteJpaRepository voteRepository;
    private final QuestionJpaRepository questionRepository;
    private final AnswerJpaRepository answerRepository;
    private final VoteMapper voteMapper;
    private final DomainEventPublisher eventPublisher;

    @Transactional
    public void castVote(CastVoteCommand command) {
        verifyPostExists(command.getPostId(), command.getPostType());

        var existingVote = voteRepository.findByVoterIdAndPostIdAndPostType(
                command.getVoterId(),
                command.getPostId(),
                command.getPostType()
        );

        VoteEntity voteEntity;
        Long postAuthorId;

        if (existingVote.isPresent()) {
            voteEntity = existingVote.get();
            Vote vote = voteMapper.toDomain(voteEntity);

            if (vote.getVoteType() != command.getVoteType()) {
                vote.changeVote(command.getVoteType());
                voteEntity = voteMapper.toEntity(vote);
                voteRepository.save(voteEntity);
            }

            postAuthorId = getPostAuthorId(command.getPostId(), command.getPostType());
        } else {
            Vote vote = Vote.create(
                    command.getVoterId(),
                    command.getPostId(),
                    command.getPostType(),
                    command.getVoteType()
            );

            voteEntity = voteMapper.toEntity(vote);
            voteEntity = voteRepository.save(voteEntity);

            postAuthorId = getPostAuthorId(command.getPostId(), command.getPostType());
        }

        Integer newScore = voteRepository.calculateScore(
                command.getPostId(),
                command.getPostType()
        );

        updatePostScore(command.getPostId(), command.getPostType(), newScore);

        eventPublisher.publish(new VoteCastEvent(
                voteEntity.getId(),
                command.getPostId(),
                command.getPostType(),
                command.getVoteType(),
                command.getVoterId(),
                postAuthorId,
                newScore
        ));
    }

    private void verifyPostExists(Long postId, PostType postType) {
        if (postType == PostType.QUESTION) {
            questionRepository.findByIdAndDeletedFalse(postId)
                    .orElseThrow(() -> new IllegalArgumentException("Question not found"));
        } else {
            answerRepository.findByIdAndDeletedFalse(postId)
                    .orElseThrow(() -> new IllegalArgumentException("Answer not found"));
        }
    }

    private Long getPostAuthorId(Long postId, PostType postType) {
        if (postType == PostType.QUESTION) {
            return questionRepository.findByIdAndDeletedFalse(postId)
                    .map(q -> q.getAuthorId())
                    .orElseThrow(() -> new IllegalArgumentException("Question not found"));
        } else {
            return answerRepository.findByIdAndDeletedFalse(postId)
                    .map(a -> a.getAuthorId())
                    .orElseThrow(() -> new IllegalArgumentException("Answer not found"));
        }
    }

    private void updatePostScore(Long postId, PostType postType, Integer newScore) {
        if (postType == PostType.QUESTION) {
            questionRepository.findByIdAndDeletedFalse(postId)
                    .ifPresent(question -> {
                        question.setScore(newScore);
                        questionRepository.save(question);
                    });
        } else {
            answerRepository.findByIdAndDeletedFalse(postId)
                    .ifPresent(answer -> {
                        answer.setScore(newScore);
                        answerRepository.save(answer);
                    });
        }
    }
}