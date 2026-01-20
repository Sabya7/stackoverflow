package com.sabya.stackoverflow.domain.event;

import lombok.Getter;

import java.util.List;

@Getter
public class QuestionCreatedEvent extends DomainEvent {
    private final Long questionId;
    private final String title;
    private final String body;
    private final Long authorId;
    private final List<String> tags;

    public QuestionCreatedEvent(Long questionId, String title, String body, Long authorId, List<String> tags) {
        this.questionId = questionId;
        this.title = title;
        this.body = body;
        this.authorId = authorId;
        this.tags = tags;
    }
}