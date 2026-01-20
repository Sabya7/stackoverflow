package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.response.SearchResponse;
import com.sabya.stackoverflow.application.query.feed.FeedProjection;
import com.sabya.stackoverflow.application.query.feed.FeedQueryService;
import com.sabya.stackoverflow.application.query.feed.GetHotFeedQuery;
import com.sabya.stackoverflow.application.query.feed.GetUnansweredQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feeds")
@RequiredArgsConstructor
public class FeedController {
    
    private final FeedQueryService feedService;
    
    @GetMapping("/hot")
    public ResponseEntity<Page<SearchResponse>> getHotFeed(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        GetHotFeedQuery query = new GetHotFeedQuery();
        query.setSort("hot");
        query.setPage(page);
        query.setSize(size);
        
        Page<FeedProjection> projections = feedService.getHotFeed(query);
        Page<SearchResponse> responses = projections.map(this::toResponse);
        
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/newest")
    public ResponseEntity<Page<SearchResponse>> getNewestFeed(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        GetHotFeedQuery query = new GetHotFeedQuery();
        query.setSort("newest");
        query.setPage(page);
        query.setSize(size);
        
        Page<FeedProjection> projections = feedService.getNewestFeed(query);
        Page<SearchResponse> responses = projections.map(this::toResponse);
        
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/unanswered")
    public ResponseEntity<Page<SearchResponse>> getUnansweredFeed(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        GetUnansweredQuery query = new GetUnansweredQuery();
        query.setPage(page);
        query.setSize(size);
        
        Page<FeedProjection> projections = feedService.getUnansweredFeed(query);
        Page<SearchResponse> responses = projections.map(this::toResponse);
        
        return ResponseEntity.ok(responses);
    }
    
    private SearchResponse toResponse(FeedProjection projection) {
        return SearchResponse.builder()
            .id(projection.getId())
            .title(projection.getTitle())
            .body(projection.getBody())
            .authorId(projection.getAuthorId())
            .tags(projection.getTags())
            .score(projection.getScore())
            .viewCount(projection.getViewCount())
            .answerCount(projection.getAnswerCount())
            .hasAcceptedAnswer(projection.getHasAcceptedAnswer())
            .createdAt(projection.getCreatedAt())
            .lastActivityAt(projection.getLastActivityAt())
            .build();
    }
}
