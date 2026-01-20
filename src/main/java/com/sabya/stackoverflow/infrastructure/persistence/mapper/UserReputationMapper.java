package com.sabya.stackoverflow.infrastructure.persistence.mapper;

import com.sabya.stackoverflow.domain.reputation.UserReputation;
import com.sabya.stackoverflow.infrastructure.persistence.entity.UserReputationEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;

@Component
public class UserReputationMapper {
    
    public UserReputationEntity toEntity(UserReputation reputation) {
        UserReputationEntity entity = new UserReputationEntity();
        if (reputation.getId() != null) {
            entity.setId(reputation.getId());
        }
        entity.setUserId(reputation.getUserId());
        entity.setReputation(reputation.getReputation());
        entity.setCreatedAt(reputation.getCreatedAt());
        entity.setUpdatedAt(reputation.getUpdatedAt());
        return entity;
    }
    
    public UserReputation toDomain(UserReputationEntity entity) {
        UserReputation reputation = UserReputation.create(entity.getUserId());
        

        setProtectedField(reputation, "id", entity.getId());
        setProtectedField(reputation, "createdAt", entity.getCreatedAt());
        setProtectedField(reputation, "updatedAt", entity.getUpdatedAt());
        

        setPrivateField(reputation, "reputation", entity.getReputation());
        
        return reputation;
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
