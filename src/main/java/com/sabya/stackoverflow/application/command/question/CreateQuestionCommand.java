package com.sabya.stackoverflow.application.command.question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class CreateQuestionCommand {
    @NotBlank(message = "Title is required")
    @Size(max = 300, message = "Title cannot exceed 300 characters")
    private String title;

    @NotBlank(message = "Body is required")
    private String body;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    private List<String> tags;
}