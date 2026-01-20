package com.sabya.stackoverflow.infrastructure.search.mapper;

import com.sabya.stackoverflow.domain.content.Question;
import com.sabya.stackoverflow.infrastructure.search.elasticsearch.QuestionDocument;
import org.springframework.stereotype.Component;

@Component
public class QuestionSearchMapper {

    public QuestionDocument toDocument(Question question, Integer answerCount) {
        return QuestionDocument.builder()
                .id(question.getId())
                .title(question.getTitle())
                .body(question.getBody())
                .authorId(question.getAuthorId())
                .tags(question.getTags())
                .score(question.getScore())
                .viewCount(question.getViewCount())
                .answerCount(answerCount != null ? answerCount : 0)
                .hasAcceptedAnswer(question.getAcceptedAnswerId() != null)
                .createdAt(question.getCreatedAt())
                .lastActivityAt(question.getUpdatedAt())
                .build();
    }

    public QuestionDocument toDocument(Question question) {
        return toDocument(question, null);
    }
}