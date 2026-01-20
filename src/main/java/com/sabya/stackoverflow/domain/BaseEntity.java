package com.sabya.stackoverflow.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
public abstract class BaseEntity {
    protected Long id;
    protected Instant createdAt;
    protected Instant updatedAt;
    
    protected BaseEntity() {
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    protected void setId(Long id) {
        this.id = id;
    }

    protected void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    protected void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    protected void markUpdated() {
        this.updatedAt = Instant.now();
    }
}
