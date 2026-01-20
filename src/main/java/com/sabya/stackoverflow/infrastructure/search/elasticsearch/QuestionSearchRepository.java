package com.sabya.stackoverflow.infrastructure.search.elasticsearch;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionSearchRepository extends ElasticsearchRepository<QuestionDocument, Long> {

    Page<QuestionDocument> findByTagsContaining(String tag, Pageable pageable);

    Page<QuestionDocument> findByTagsIn(List<String> tags, Pageable pageable);

    Page<QuestionDocument> findByAuthorId(Long authorId, Pageable pageable);

    Page<QuestionDocument> findByHasAcceptedAnswerFalse(Pageable pageable);
}