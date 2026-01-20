package com.sabya.stackoverflow.domain.event;


import lombok.Getter;

@Getter
public class AnswerAcceptedEvent extends DomainEvent {
    private final Long questionId;
    private final Long answerId;
    private final Long questionAuthorId;
    private final Long answerAuthorId;

    public AnswerAcceptedEvent(Long questionId, Long answerId, Long questionAuthorId, Long answerAuthorId) {
        this.questionId = questionId;
        this.answerId = answerId;
        this.questionAuthorId = questionAuthorId;
        this.answerAuthorId = answerAuthorId;
    }
}