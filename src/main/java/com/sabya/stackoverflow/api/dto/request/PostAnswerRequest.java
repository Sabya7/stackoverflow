package com.sabya.stackoverflow.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostAnswerRequest {
    @NotBlank(message = "Body is required")
    private String body;

    @NotNull(message = "Author ID is required")
    private Long authorId;
}