package com.sabya.stackoverflow.application.command.answer;

import com.sabya.stackoverflow.domain.content.Answer;
import com.sabya.stackoverflow.domain.event.AnswerPostedEvent;
import com.sabya.stackoverflow.infrastructure.event.DomainEventPublisher;
import com.sabya.stackoverflow.infrastructure.persistence.entity.AnswerEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.mapper.AnswerMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnswerCommandService {

    private final AnswerJpaRepository answerRepository;
    private final QuestionJpaRepository questionRepository;
    private final AnswerMapper answerMapper;
    private final DomainEventPublisher eventPublisher;

    @Transactional
    public Long postAnswer(PostAnswerCommand command) {
        questionRepository.findByIdAndDeletedFalse(command.getQuestionId())
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        Answer answer = Answer.create(
                command.getBody(),
                command.getQuestionId(),
                command.getAuthorId()
        );

        AnswerEntity entity = answerMapper.toEntity(answer);
        AnswerEntity saved = answerRepository.save(entity);

        eventPublisher.publish(new AnswerPostedEvent(
                saved.getId(),
                saved.getQuestionId(),
                saved.getBody(),
                saved.getAuthorId()
        ));

        return saved.getId();
    }

    @Transactional
    public void updateAnswer(Long answerId, String body) {
        AnswerEntity entity = answerRepository.findByIdAndDeletedFalse(answerId)
                .orElseThrow(() -> new IllegalArgumentException("Answer not found"));

        Answer answer = answerMapper.toDomain(entity);
        answer.update(body);

        AnswerEntity updated = answerMapper.toEntity(answer);
        answerRepository.save(updated);
    }

    @Transactional
    public void deleteAnswer(Long answerId) {
        AnswerEntity entity = answerRepository.findByIdAndDeletedFalse(answerId)
                .orElseThrow(() -> new IllegalArgumentException("Answer not found"));

        Answer answer = answerMapper.toDomain(entity);
        answer.delete();

        AnswerEntity updated = answerMapper.toEntity(answer);
        answerRepository.save(updated);
    }
}