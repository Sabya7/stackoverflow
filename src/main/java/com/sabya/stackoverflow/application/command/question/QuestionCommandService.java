package com.sabya.stackoverflow.application.command.question;

import com.sabya.stackoverflow.domain.content.Question;
import com.sabya.stackoverflow.domain.event.QuestionCreatedEvent;
import com.sabya.stackoverflow.infrastructure.event.DomainEventPublisher;
import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.mapper.QuestionMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionCommandService {

    private final QuestionJpaRepository questionRepository;
    private final QuestionMapper questionMapper;
    private final DomainEventPublisher eventPublisher;

    @Transactional
    public Long createQuestion(CreateQuestionCommand command) {
        Question question = Question.create(
                command.getTitle(),
                command.getBody(),
                command.getAuthorId(),
                command.getTags() != null ? command.getTags() : java.util.List.of()
        );

        QuestionEntity entity = questionMapper.toEntity(question);
        QuestionEntity saved = questionRepository.save(entity);

        eventPublisher.publish(new QuestionCreatedEvent(
                saved.getId(),
                saved.getTitle(),
                saved.getBody(),
                saved.getAuthorId(),
                saved.getTags()
        ));

        return saved.getId();
    }

    @Transactional
    public void updateQuestion(UpdateQuestionCommand command) {
        QuestionEntity entity = questionRepository.findByIdAndDeletedFalse(command.getQuestionId())
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        Question question = questionMapper.toDomain(entity);
        question.update(command.getTitle(), command.getBody());

        QuestionEntity updated = questionMapper.toEntity(question);
        questionRepository.save(updated);
    }

    @Transactional
    public void deleteQuestion(Long questionId) {
        QuestionEntity entity = questionRepository.findByIdAndDeletedFalse(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        Question question = questionMapper.toDomain(entity);
        question.delete();

        QuestionEntity updated = questionMapper.toEntity(question);
        questionRepository.save(updated);
    }

    @Transactional
    public void acceptAnswer(Long questionId, Long answerId) {
        QuestionEntity entity = questionRepository.findByIdAndDeletedFalse(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        Question question = questionMapper.toDomain(entity);
        question.acceptAnswer(answerId);

        QuestionEntity updated = questionMapper.toEntity(question);
        questionRepository.save(updated);
    }
}