package com.sabya.stackoverflow.api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class AnswerResponse {
    private Long id;
    private String body;
    private Long questionId;
    private Long authorId;
    private Integer score;
    private Boolean accepted;
    private Instant createdAt;
    private Instant updatedAt;
}