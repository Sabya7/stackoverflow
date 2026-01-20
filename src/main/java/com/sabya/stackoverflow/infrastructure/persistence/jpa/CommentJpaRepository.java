package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.infrastructure.persistence.entity.CommentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CommentJpaRepository extends JpaRepository<CommentEntity, Long> {

    Optional<CommentEntity> findByIdAndDeletedFalse(Long id);

    List<CommentEntity> findByPostIdAndPostTypeAndDeletedFalseOrderByCreatedAtAsc(Long postId, PostType postType);
}