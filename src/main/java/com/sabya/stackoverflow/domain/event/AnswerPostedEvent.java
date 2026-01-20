package com.sabya.stackoverflow.domain.event;

import lombok.Getter;

@Getter
public class AnswerPostedEvent extends DomainEvent {
    private final Long answerId;
    private final Long questionId;
    private final String body;
    private final Long authorId;

    public AnswerPostedEvent(Long answerId, Long questionId, String body, Long authorId) {
        this.answerId = answerId;
        this.questionId = questionId;
        this.body = body;
        this.authorId = authorId;
    }
}