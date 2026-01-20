package com.sabya.stackoverflow.application.query.feed;

import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.AnswerJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedQueryService {

    private final QuestionJpaRepository questionRepository;
    private final AnswerJpaRepository answerRepository;

    public Page<FeedProjection> getHotFeed(GetHotFeedQuery query) {
        Pageable pageable = createPageable(query.getPage(), query.getSize());

        Instant since = Instant.now().minus(7, ChronoUnit.DAYS);
        List<QuestionEntity> hotQuestions = questionRepository.findHotQuestions(since);

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), hotQuestions.size());
        List<QuestionEntity> pageContent = hotQuestions.subList(start, end);

        List<FeedProjection> projections = pageContent.stream()
                .map(this::toFeedProjection)
                .collect(Collectors.toList());

        return new PageImpl<>(
                projections,
                pageable,
                hotQuestions.size()
        );
    }

    public Page<FeedProjection> getUnansweredFeed(GetUnansweredQuery query) {
        Pageable pageable = createPageable(query.getPage(), query.getSize());

        Page<QuestionEntity> unanswered = questionRepository.findUnansweredQuestions(pageable);

        List<FeedProjection> projections = unanswered.getContent().stream()
                .map(this::toFeedProjection)
                .collect(Collectors.toList());

        return new org.springframework.data.domain.PageImpl<>(
                projections,
                unanswered.getPageable(),
                unanswered.getTotalElements()
        );
    }

    public Page<FeedProjection> getNewestFeed(GetHotFeedQuery query) {
        Pageable pageable = PageRequest.of(
                query.getPage() != null && query.getPage() > 0 ? query.getPage() - 1 : 0,
                query.getSize() != null && query.getSize() > 0 ? query.getSize() : 20,
                Sort.by(Sort.Direction.DESC, "createdAt")
        );

        Page<QuestionEntity> newest = questionRepository.findByDeletedFalseOrderByCreatedAtDesc(pageable);

        List<FeedProjection> projections = newest.getContent().stream()
                .map(this::toFeedProjection)
                .collect(Collectors.toList());

        return new PageImpl<>(
                projections,
                newest.getPageable(),
                newest.getTotalElements()
        );
    }

    private FeedProjection toFeedProjection(QuestionEntity entity) {
        Long answerCount = answerRepository.countByQuestionId(entity.getId());

        return FeedProjection.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .body(entity.getBody())
                .authorId(entity.getAuthorId())
                .tags(entity.getTags())
                .score(entity.getScore())
                .viewCount(entity.getViewCount())
                .answerCount(answerCount.intValue())
                .hasAcceptedAnswer(entity.getAcceptedAnswerId() != null)
                .createdAt(entity.getCreatedAt())
                .lastActivityAt(entity.getLastActivityAt())
                .build();
    }

    private Pageable createPageable(Integer page, Integer size) {
        int pageNum = page != null && page > 0 ? page - 1 : 0;
        int pageSize = size != null && size > 0 ? size : 20;
        return PageRequest.of(pageNum, pageSize);
    }
}