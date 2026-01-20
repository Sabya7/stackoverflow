package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.response.SearchResponse;
import com.sabya.stackoverflow.application.query.search.SearchProjection;
import com.sabya.stackoverflow.application.query.search.SearchQueryService;
import com.sabya.stackoverflow.application.query.search.SearchQuestionsQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {
    
    private final SearchQueryService searchService;
    
    @GetMapping
    public ResponseEntity<Page<SearchResponse>> searchQuestions(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String tags,
            @RequestParam(defaultValue = "relevance") String sort,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "20") Integer size) {
        
        SearchQuestionsQuery query = new SearchQuestionsQuery();
        query.setQuery(q);
        if (tags != null && !tags.isEmpty()) {
            query.setTags(java.util.Arrays.asList(tags.split(",")));
        }
        query.setSort(sort);
        query.setPage(page);
        query.setSize(size);
        
        Page<SearchProjection> projections = searchService.searchQuestions(query);
        
        Page<SearchResponse> responses = projections.map(this::toResponse);
        
        return ResponseEntity.ok(responses);
    }
    
    private SearchResponse toResponse(SearchProjection projection) {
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
