package com.sabya.stackoverflow.application.command.tag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddTagCommand {
    @NotNull(message = "Question ID is required")
    private Long questionId;

    @NotBlank(message = "Tag name is required")
    private String tagName;
}