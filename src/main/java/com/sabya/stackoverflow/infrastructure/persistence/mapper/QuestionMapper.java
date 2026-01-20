package com.sabya.stackoverflow.infrastructure.persistence.mapper;

import com.sabya.stackoverflow.domain.content.Question;
import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.time.Instant;

@Component
public class QuestionMapper {
    
    public QuestionEntity toEntity(Question question) {
        QuestionEntity entity = new QuestionEntity();
        if (question.getId() != null) {
            entity.setId(question.getId());
        }
        entity.setTitle(question.getTitle());
        entity.setBody(question.getBody());
        entity.setAuthorId(question.getAuthorId());
        entity.setTags(new java.util.ArrayList<>(question.getTags()));
        entity.setViewCount(question.getViewCount());
        entity.setScore(question.getScore());
        entity.setAcceptedAnswerId(question.getAcceptedAnswerId());
        entity.setDeleted(question.isDeleted());
        if (question.isDeleted()) {
            entity.setDeletedAt(Instant.now());
        }
        entity.setCreatedAt(question.getCreatedAt());
        entity.setUpdatedAt(question.getUpdatedAt());
        entity.setLastActivityAt(question.getUpdatedAt());
        return entity;
    }
    
    public Question toDomain(QuestionEntity entity) {
        Question question = Question.create(
            entity.getTitle(),
            entity.getBody(),
            entity.getAuthorId(),
            entity.getTags()
        );
        
        setProtectedField(question, "id", entity.getId());
        setProtectedField(question, "createdAt", entity.getCreatedAt());
        setProtectedField(question, "updatedAt", entity.getUpdatedAt());
        
        setPrivateField(question, "viewCount", entity.getViewCount());
        setPrivateField(question, "score", entity.getScore());
        setPrivateField(question, "acceptedAnswerId", entity.getAcceptedAnswerId());
        setPrivateField(question, "deleted", entity.getDeleted());
        
        return question;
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
