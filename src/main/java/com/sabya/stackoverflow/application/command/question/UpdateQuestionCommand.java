package com.sabya.stackoverflow.application.command.question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateQuestionCommand {
    @NotNull(message = "Question ID is required")
    private Long questionId;

    @NotBlank(message = "Title is required")
    @Size(max = 300, message = "Title cannot exceed 300 characters")
    private String title;

    @NotBlank(message = "Body is required")
    private String body;
}