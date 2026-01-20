package com.sabya.stackoverflow.infrastructure.persistence.mapper;

import com.sabya.stackoverflow.domain.interaction.Vote;
import com.sabya.stackoverflow.infrastructure.persistence.entity.VoteEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;

@Component
public class VoteMapper {
    
    public VoteEntity toEntity(Vote vote) {
        VoteEntity entity = new VoteEntity();
        if (vote.getId() != null) {
            entity.setId(vote.getId());
        }
        entity.setVoterId(vote.getVoterId());
        entity.setPostId(vote.getPostId());
        entity.setPostType(vote.getPostType());
        entity.setVoteType(vote.getVoteType());
        entity.setCreatedAt(vote.getCreatedAt());
        entity.setUpdatedAt(vote.getUpdatedAt());
        return entity;
    }
    
    public Vote toDomain(VoteEntity entity) {
        Vote vote = Vote.create(
            entity.getVoterId(),
            entity.getPostId(),
            entity.getPostType(),
            entity.getVoteType()
        );
        
        setProtectedField(vote, "id", entity.getId());
        setProtectedField(vote, "createdAt", entity.getCreatedAt());
        setProtectedField(vote, "updatedAt", entity.getUpdatedAt());
        
        return vote;
    }
    
    private void setProtectedField(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getSuperclass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(obj, value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set field: " + fieldName, e);
        }
    }
}
