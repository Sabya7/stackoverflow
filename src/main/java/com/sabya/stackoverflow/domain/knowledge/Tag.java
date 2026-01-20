package com.sabya.stackoverflow.domain.knowledge;

import com.sabya.stackoverflow.domain.BaseEntity;
import lombok.Getter;

@Getter
public class Tag extends BaseEntity {
    private String name;
    private String description;
    private Integer usageCount;

    private Tag() {
        this.usageCount = 0;
    }

    public static Tag create(String name, String description) {
        Tag tag = new Tag();
        tag.name = validateName(name);
        tag.description = description != null ? description.trim() : "";
        return tag;
    }

    private static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Tag name cannot be empty");
        }
        String normalized = name.trim().toLowerCase().replaceAll("\\s+", "-");
        if (normalized.length() > 50) {
            throw new IllegalArgumentException("Tag name cannot exceed 50 characters");
        }
        if (!normalized.matches("^[a-z0-9-]+$")) {
            throw new IllegalArgumentException("Tag name can only contain lowercase letters, numbers, and hyphens");
        }
        return normalized;
    }

    public void updateDescription(String description) {
        this.description = description != null ? description.trim() : "";
        markUpdated();
    }

    public void incrementUsageCount() {
        this.usageCount++;
    }

    public void decrementUsageCount() {
        if (this.usageCount > 0) {
            this.usageCount--;
        }
    }
}