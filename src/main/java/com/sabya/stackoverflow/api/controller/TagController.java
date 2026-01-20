package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.response.QuestionResponse;
import com.sabya.stackoverflow.application.command.tag.AddTagCommand;
import com.sabya.stackoverflow.application.command.tag.TagCommandService;
import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import com.sabya.stackoverflow.infrastructure.persistence.entity.TagEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.TagJpaRepository;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {
    
    private final TagJpaRepository tagRepository;
    private final TagCommandService tagCommandService;
    private final QuestionJpaRepository questionRepository;
    
    @GetMapping
    public ResponseEntity<Page<TagResponse>> getTags(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TagEntity> tags = tagRepository.findByOrderByUsageCountDesc(pageable);
        
        Page<TagResponse> responses = tags.map(tag -> TagResponse.builder()
            .id(tag.getId())
            .name(tag.getName())
            .description(tag.getDescription())
            .usageCount(tag.getUsageCount())
            .build());
        
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{tagName}/questions")
    public ResponseEntity<Page<QuestionResponse>> getQuestionsByTag(
            @PathVariable String tagName,
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<QuestionEntity> questions = questionRepository.findByTag(tagName, pageable);
        
        Page<QuestionResponse> responses = questions.map(this::toQuestionResponse);
        
        return ResponseEntity.ok(responses);
    }
    
    @PostMapping("/{tagName}")
    public ResponseEntity<Void> createTag(
            @PathVariable String tagName,
            @RequestParam(required = false) String description) {
        tagCommandService.createTag(tagName, description != null ? description : "");
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/questions/{questionId}")
    public ResponseEntity<Void> addTagToQuestion(
            @PathVariable Long questionId,
            @RequestParam String tagName) {
        AddTagCommand command = new AddTagCommand();
        command.setQuestionId(questionId);
        command.setTagName(tagName);
        tagCommandService.addTagToQuestion(command);
        return ResponseEntity.noContent().build();
    }
    
    private QuestionResponse toQuestionResponse(QuestionEntity entity) {
        return QuestionResponse.builder()
            .id(entity.getId())
            .title(entity.getTitle())
            .body(entity.getBody())
            .authorId(entity.getAuthorId())
            .tags(entity.getTags())
            .viewCount(entity.getViewCount())
            .score(entity.getScore())
            .answerCount(0)
            .acceptedAnswerId(entity.getAcceptedAnswerId())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .lastActivityAt(entity.getLastActivityAt())
            .build();
    }
    
    @Data
    @Builder
    private static class TagResponse {
        private Long id;
        private String name;
        private String description;
        private Integer usageCount;
    }
}
