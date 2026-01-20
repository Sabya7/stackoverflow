package com.sabya.stackoverflow.domain.content;

import com.sabya.stackoverflow.domain.BaseEntity;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Question extends BaseEntity {

    private String title;
    private String body;
    private Long authorId;
    private List<String> tags;
    private Integer viewCount;
    private Integer score;
    private Long acceptedAnswerId;
    private boolean deleted;

    private Question() {
        this.tags = new ArrayList<>();
        this.viewCount = 0;
        this.score = 0;
        this.deleted = false;
    }

    public static Question create(String title, String body, Long authorId, List<String> tags) {
        Question question = new Question();
        question.title = validateTitle(title);
        question.body = validateBody(body);
        question.authorId = authorId;
        question.tags = new ArrayList<>(tags);
        return question;
    }

    private static String validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Question title cannot be empty");
        }
        if (title.length() > 300) {
            throw new IllegalArgumentException("Question title cannot exceed 300 characters");
        }
        return title.trim();
    }

    private static String validateBody(String body) {
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Question body cannot be empty");
        }
        return body.trim();
    }

    public void update(String title, String body) {
        this.title = validateTitle(title);
        this.body = validateBody(body);
        markUpdated();
    }

    public void acceptAnswer(Long answerId) {
        if (this.acceptedAnswerId != null) {
            throw new IllegalStateException("Question already has an accepted answer");
        }
        this.acceptedAnswerId = answerId;
        markUpdated();
    }

    public void incrementViewCount() {
        this.viewCount++;
    }

    public void updateScore(int delta) {
        this.score += delta;
    }

    public void delete() {
        this.deleted = true;
        markUpdated();
    }
}