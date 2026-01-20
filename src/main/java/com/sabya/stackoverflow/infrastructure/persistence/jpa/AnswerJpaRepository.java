package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.infrastructure.persistence.entity.AnswerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnswerJpaRepository extends JpaRepository<AnswerEntity, Long> {

    Optional<AnswerEntity> findByIdAndDeletedFalse(Long id);

    List<AnswerEntity> findByQuestionIdAndDeletedFalseOrderByAcceptedDescScoreDescCreatedAtAsc(Long questionId);

    List<AnswerEntity> findByQuestionIdAndDeletedFalseOrderByScoreDescCreatedAtAsc(Long questionId);

    List<AnswerEntity> findByQuestionIdAndDeletedFalseOrderByCreatedAtDesc(Long questionId);

    List<AnswerEntity> findByQuestionIdAndDeletedFalseOrderByCreatedAtAsc(Long questionId);

    @Query("SELECT COUNT(a) FROM AnswerEntity a WHERE a.questionId = :questionId AND a.deleted = false")
    Long countByQuestionId(@Param("questionId") Long questionId);

    List<AnswerEntity> findByAuthorIdAndDeletedFalse(Long authorId);
}