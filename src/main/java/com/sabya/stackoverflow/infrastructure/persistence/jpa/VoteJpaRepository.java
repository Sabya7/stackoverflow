package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.infrastructure.persistence.entity.VoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoteJpaRepository extends JpaRepository<VoteEntity, Long> {

    Optional<VoteEntity> findByVoterIdAndPostIdAndPostType(Long voterId, Long postId, PostType postType);

    @Query("SELECT COALESCE(SUM(CASE WHEN v.voteType = 'UPVOTE' THEN 1 ELSE -1 END), 0) FROM VoteEntity v WHERE v.postId = :postId AND v.postType = :postType")
    Integer calculateScore(@Param("postId") Long postId, @Param("postType") PostType postType);

    @Query("SELECT COUNT(v) FROM VoteEntity v WHERE v.postId = :postId AND v.postType = :postType AND v.voteType = 'UPVOTE'")
    Long countUpvotes(@Param("postId") Long postId, @Param("postType") PostType postType);

    @Query("SELECT COUNT(v) FROM VoteEntity v WHERE v.postId = :postId AND v.postType = :postType AND v.voteType = 'DOWNVOTE'")
    Long countDownvotes(@Param("postId") Long postId, @Param("postType") PostType postType);
}