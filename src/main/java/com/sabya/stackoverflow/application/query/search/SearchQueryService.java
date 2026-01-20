package com.sabya.stackoverflow.application.query.search;

import com.sabya.stackoverflow.infrastructure.search.elasticsearch.QuestionDocument;
import com.sabya.stackoverflow.infrastructure.search.elasticsearch.QuestionSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchQueryService {

    private final QuestionSearchRepository searchRepository;

    public Page<SearchProjection> searchQuestions(SearchQuestionsQuery query) {
        Pageable pageable = createPageable(query.getPage(), query.getSize(), query.getSort());

        Page<QuestionDocument> documents;

        if (query.getQuery() != null && !query.getQuery().trim().isEmpty()) {
            documents = searchRepository.findAll(pageable);
        } else if (query.getTags() != null && !query.getTags().isEmpty()) {
            documents = searchRepository.findByTagsIn(query.getTags(), pageable);
        } else {
            documents = searchRepository.findAll(pageable);
        }

        List<SearchProjection> projections = documents.getContent().stream()
                .map(this::toProjection)
                .collect(Collectors.toList());

        return new org.springframework.data.domain.PageImpl<>(
                projections,
                documents.getPageable(),
                documents.getTotalElements()
        );
    }

    private SearchProjection toProjection(QuestionDocument doc) {
        return SearchProjection.builder()
                .id(doc.getId())
                .title(doc.getTitle())
                .body(doc.getBody())
                .authorId(doc.getAuthorId())
                .tags(doc.getTags())
                .score(doc.getScore())
                .viewCount(doc.getViewCount())
                .answerCount(doc.getAnswerCount())
                .hasAcceptedAnswer(doc.getHasAcceptedAnswer())
                .createdAt(doc.getCreatedAt())
                .lastActivityAt(doc.getLastActivityAt())
                .build();
    }

    private Pageable createPageable(Integer page, Integer size, String sort) {
        int pageNum = page != null && page > 0 ? page - 1 : 0;
        int pageSize = size != null && size > 0 ? size : 20;

        Sort sortObj = Sort.by(Sort.Direction.DESC, "createdAt");
        if (sort != null) {
            switch (sort.toLowerCase()) {
                case "newest":
                    sortObj = Sort.by(Sort.Direction.DESC, "createdAt");
                    break;
                case "hot":
                    sortObj = Sort.by(Sort.Direction.DESC, "lastActivityAt", "score");
                    break;
                case "most_voted":
                    sortObj = Sort.by(Sort.Direction.DESC, "score");
                    break;
                default:
                    sortObj = Sort.by(Sort.Direction.DESC, "score", "createdAt");
            }
        }

        return PageRequest.of(pageNum, pageSize, sortObj);
    }
}