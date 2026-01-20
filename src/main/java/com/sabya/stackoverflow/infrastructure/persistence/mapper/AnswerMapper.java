package com.sabya.stackoverflow.infrastructure.persistence.mapper;

import com.sabya.stackoverflow.domain.content.Answer;
import com.sabya.stackoverflow.infrastructure.persistence.entity.AnswerEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.time.Instant;

@Component
public class AnswerMapper {
    
    public AnswerEntity toEntity(Answer answer) {
        AnswerEntity entity = new AnswerEntity();
        if (answer.getId() != null) {
            entity.setId(answer.getId());
        }
        entity.setBody(answer.getBody());
        entity.setQuestionId(answer.getQuestionId());
        entity.setAuthorId(answer.getAuthorId());
        entity.setScore(answer.getScore());
        entity.setAccepted(answer.isAccepted());
        entity.setDeleted(answer.isDeleted());
        if (answer.isDeleted()) {
            entity.setDeletedAt(Instant.now());
        }
        entity.setCreatedAt(answer.getCreatedAt());
        entity.setUpdatedAt(answer.getUpdatedAt());
        return entity;
    }
    
    public Answer toDomain(AnswerEntity entity) {
        Answer answer = Answer.create(
            entity.getBody(),
            entity.getQuestionId(),
            entity.getAuthorId()
        );
        
        setProtectedField(answer, "id", entity.getId());
        setProtectedField(answer, "createdAt", entity.getCreatedAt());
        setProtectedField(answer, "updatedAt", entity.getUpdatedAt());
        
        setPrivateField(answer, "score", entity.getScore());
        setPrivateField(answer, "accepted", entity.getAccepted());
        setPrivateField(answer, "deleted", entity.getDeleted());
        
        return answer;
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
    
    private void setPrivateField(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(obj, value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set field: " + fieldName, e);
        }
    }
}
