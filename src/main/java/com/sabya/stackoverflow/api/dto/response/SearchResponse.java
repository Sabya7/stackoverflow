package com.sabya.stackoverflow.api.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponse {
    private Long id;
    private String title;
    private String body;
    private Long authorId;
    private List<String> tags;
    private Integer score;
    private Integer viewCount;
    private Integer answerCount;
    private Boolean hasAcceptedAnswer;
    private Instant createdAt;
    private Instant lastActivityAt;
}