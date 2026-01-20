package com.sabya.stackoverflow.application.query.question;

import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionQueryService {

    private final QuestionJpaRepository questionRepository;
    private final AnswerJpaRepository answerRepository;

    public QuestionProjection getQuestion(Long questionId) {
        QuestionEntity entity = questionRepository.findByIdAndDeletedFalse(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        entity.setViewCount(entity.getViewCount() + 1);
        questionRepository.save(entity);

        Long answerCount = answerRepository.countByQuestionId(questionId);

        return QuestionProjection.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .body(entity.getBody())
                .authorId(entity.getAuthorId())
                .tags(entity.getTags())
                .viewCount(entity.getViewCount())
                .score(entity.getScore())
                .answerCount(answerCount.intValue())
                .acceptedAnswerId(entity.getAcceptedAnswerId())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .lastActivityAt(entity.getLastActivityAt())
                .build();
    }
}