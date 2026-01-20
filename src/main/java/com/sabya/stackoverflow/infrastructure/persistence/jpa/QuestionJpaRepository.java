package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionJpaRepository extends JpaRepository<QuestionEntity, Long> {

    Optional<QuestionEntity> findByIdAndDeletedFalse(Long id);

    Page<QuestionEntity> findByDeletedFalseOrderByCreatedAtDesc(Pageable pageable);

    @Query("SELECT q FROM QuestionEntity q WHERE q.deleted = false AND q.acceptedAnswerId IS NULL ORDER BY q.createdAt DESC")
    Page<QuestionEntity> findUnansweredQuestions(Pageable pageable);

    @Query("SELECT q FROM QuestionEntity q WHERE q.deleted = false AND :tag MEMBER OF q.tags ORDER BY q.createdAt DESC")
    Page<QuestionEntity> findByTag(@Param("tag") String tag, Pageable pageable);

    @Query("SELECT q FROM QuestionEntity q WHERE q.deleted = false AND q.lastActivityAt >= :since ORDER BY q.score DESC, q.lastActivityAt DESC")
    List<QuestionEntity> findHotQuestions(@Param("since") Instant since);

    Page<QuestionEntity> findByAuthorIdAndDeletedFalse(Long authorId, Pageable pageable);
}