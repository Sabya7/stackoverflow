package com.sabya.stackoverflow.domain.content;

import com.sabya.stackoverflow.domain.BaseEntity;
import lombok.Getter;

@Getter
public class Answer extends BaseEntity {
    private String body;
    private Long questionId;
    private Long authorId;
    private Integer score;
    private boolean accepted;
    private boolean deleted;

    private Answer() {
        this.score = 0;
        this.accepted = false;
        this.deleted = false;
    }

    public static Answer create(String body, Long questionId, Long authorId) {
        Answer answer = new Answer();
        answer.body = validateBody(body);
        answer.questionId = questionId;
        answer.authorId = authorId;
        return answer;
    }

    private static String validateBody(String body) {
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Answer body cannot be empty");
        }
        return body.trim();
    }

    public void update(String body) {
        this.body = validateBody(body);
        markUpdated();
    }

    public void markAsAccepted() {
        this.accepted = true;
        markUpdated();
    }

    public void unmarkAsAccepted() {
        this.accepted = false;
        markUpdated();
    }

    public void updateScore(int delta) {
        this.score += delta;
    }

    public void delete() {
        this.deleted = true;
        markUpdated();
    }

}