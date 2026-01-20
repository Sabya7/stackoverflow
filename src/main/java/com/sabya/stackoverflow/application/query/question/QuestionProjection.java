package com.sabya.stackoverflow.application.query.question;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class QuestionProjection {
    private Long id;
    private String title;
    private String body;
    private Long authorId;
    private List<String> tags;
    private Integer viewCount;
    private Integer score;
    private Integer answerCount;
    private Long acceptedAnswerId;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastActivityAt;
}