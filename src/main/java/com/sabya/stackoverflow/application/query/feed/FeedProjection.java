package com.sabya.stackoverflow.application.query.feed;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class FeedProjection {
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
