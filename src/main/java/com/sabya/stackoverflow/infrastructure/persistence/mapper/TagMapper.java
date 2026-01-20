package com.sabya.stackoverflow.infrastructure.persistence.mapper;

import com.sabya.stackoverflow.domain.knowledge.Tag;
import com.sabya.stackoverflow.infrastructure.persistence.entity.TagEntity;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;

@Component
public class TagMapper {
    
    public TagEntity toEntity(Tag tag) {
        TagEntity entity = new TagEntity();
        if (tag.getId() != null) {
            entity.setId(tag.getId());
        }
        entity.setName(tag.getName());
        entity.setDescription(tag.getDescription());
        entity.setUsageCount(tag.getUsageCount());
        entity.setCreatedAt(tag.getCreatedAt());
        entity.setUpdatedAt(tag.getUpdatedAt());
        return entity;
    }
    
    public Tag toDomain(TagEntity entity) {
        Tag tag = Tag.create(
            entity.getName(),
            entity.getDescription()
        );
        
        setProtectedField(tag, "id", entity.getId());
        setProtectedField(tag, "createdAt", entity.getCreatedAt());
        setProtectedField(tag, "updatedAt", entity.getUpdatedAt());
        
        setPrivateField(tag, "usageCount", entity.getUsageCount());
        
        return tag;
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
