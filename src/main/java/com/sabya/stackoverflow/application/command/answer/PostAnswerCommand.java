package com.sabya.stackoverflow.application.command.answer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostAnswerCommand {
    @NotNull(message = "Question ID is required")
    private Long questionId;

    @NotBlank(message = "Body is required")
    private String body;

    @NotNull(message = "Author ID is required")
    private Long authorId;
}