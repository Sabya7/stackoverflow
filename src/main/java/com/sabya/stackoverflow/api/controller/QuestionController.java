package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.request.CreateQuestionRequest;
import com.sabya.stackoverflow.api.dto.response.QuestionResponse;
import com.sabya.stackoverflow.application.command.question.CreateQuestionCommand;
import com.sabya.stackoverflow.application.command.question.QuestionCommandService;
import com.sabya.stackoverflow.application.command.question.UpdateQuestionCommand;
import com.sabya.stackoverflow.application.query.question.QuestionProjection;
import com.sabya.stackoverflow.application.query.question.QuestionQueryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionCommandService commandService;
    private final QuestionQueryService queryService;

    @PostMapping
    public ResponseEntity<QuestionResponse> createQuestion(@Valid @RequestBody CreateQuestionRequest request) {
        CreateQuestionCommand command = new CreateQuestionCommand();
        command.setTitle(request.getTitle());
        command.setBody(request.getBody());
        command.setAuthorId(request.getAuthorId());
        command.setTags(request.getTags());

        Long questionId = commandService.createQuestion(command);

        QuestionProjection projection = queryService.getQuestion(questionId);
        QuestionResponse response = toResponse(projection);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionResponse> getQuestion(@PathVariable Long id) {
        QuestionProjection projection = queryService.getQuestion(id);
        QuestionResponse response = toResponse(projection);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody CreateQuestionRequest request) {
        UpdateQuestionCommand command = new UpdateQuestionCommand();
        command.setQuestionId(id);
        command.setTitle(request.getTitle());
        command.setBody(request.getBody());

        commandService.updateQuestion(command);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        commandService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{questionId}/answers/{answerId}/accept")
    public ResponseEntity<Void> acceptAnswer(
            @PathVariable Long questionId,
            @PathVariable Long answerId) {
        commandService.acceptAnswer(questionId, answerId);
        return ResponseEntity.noContent().build();
    }

    private QuestionResponse toResponse(QuestionProjection projection) {
        return QuestionResponse.builder()
                .id(projection.getId())
                .title(projection.getTitle())
                .body(projection.getBody())
                .authorId(projection.getAuthorId())
                .tags(projection.getTags())
                .viewCount(projection.getViewCount())
                .score(projection.getScore())
                .answerCount(projection.getAnswerCount())
                .acceptedAnswerId(projection.getAcceptedAnswerId())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .lastActivityAt(projection.getLastActivityAt())
                .build();
    }
}