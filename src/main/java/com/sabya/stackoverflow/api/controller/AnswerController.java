package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.request.PostAnswerRequest;
import com.sabya.stackoverflow.api.dto.response.AnswerResponse;
import com.sabya.stackoverflow.application.command.answer.AnswerCommandService;
import com.sabya.stackoverflow.application.command.answer.PostAnswerCommand;
import com.sabya.stackoverflow.infrastructure.persistence.entity.AnswerEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/questions/{questionId}/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerCommandService commandService;
    private final AnswerJpaRepository answerRepository;

    @PostMapping
    public ResponseEntity<AnswerResponse> postAnswer(
            @PathVariable Long questionId,
            @Valid @RequestBody PostAnswerRequest request) {
        PostAnswerCommand command = new PostAnswerCommand();
        command.setQuestionId(questionId);
        command.setBody(request.getBody());
        command.setAuthorId(request.getAuthorId());

        Long answerId = commandService.postAnswer(command);

        AnswerEntity entity = answerRepository.findByIdAndDeletedFalse(answerId)
                .orElseThrow(() -> new IllegalArgumentException("Answer not found"));
        AnswerResponse response = toResponse(entity);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AnswerResponse>> getAnswers(
            @PathVariable Long questionId,
            @RequestParam(defaultValue = "score") String sort) {
        List<AnswerEntity> answers;

        switch (sort.toLowerCase()) {
            case "newest":
                answers = answerRepository.findByQuestionIdAndDeletedFalseOrderByCreatedAtDesc(questionId);
                break;
            case "oldest":
                answers = answerRepository.findByQuestionIdAndDeletedFalseOrderByCreatedAtAsc(questionId);
                break;
            case "trending":
                answers = answerRepository.findByQuestionIdAndDeletedFalseOrderByScoreDescCreatedAtAsc(questionId);
                break;
            default:
                answers = answerRepository.findByQuestionIdAndDeletedFalseOrderByAcceptedDescScoreDescCreatedAtAsc(questionId);
        }

        List<AnswerResponse> responses = answers.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{answerId}")
    public ResponseEntity<Void> updateAnswer(
            @PathVariable Long questionId,
            @PathVariable Long answerId,
            @Valid @RequestBody PostAnswerRequest request) {
        commandService.updateAnswer(answerId, request.getBody());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{answerId}")
    public ResponseEntity<Void> deleteAnswer(
            @PathVariable Long questionId,
            @PathVariable Long answerId) {
        commandService.deleteAnswer(answerId);
        return ResponseEntity.noContent().build();
    }

    private AnswerResponse toResponse(AnswerEntity entity) {
        return AnswerResponse.builder()
                .id(entity.getId())
                .body(entity.getBody())
                .questionId(entity.getQuestionId())
                .authorId(entity.getAuthorId())
                .score(entity.getScore())
                .accepted(entity.getAccepted())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}