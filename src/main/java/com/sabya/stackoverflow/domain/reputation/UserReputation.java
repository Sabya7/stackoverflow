package com.sabya.stackoverflow.domain.reputation;

import com.sabya.stackoverflow.domain.BaseEntity;
import lombok.Getter;

@Getter
public class UserReputation extends BaseEntity {
    private Long userId;
    private Integer reputation;

    private UserReputation() {
        this.reputation = 0;
    }

    public static UserReputation create(Long userId) {
        UserReputation userReputation = new UserReputation();
        userReputation.userId = userId;
        userReputation.reputation = 0;
        return userReputation;
    }

    public void addPoints(int points) {
        this.reputation += points;
        markUpdated();
    }

    public void subtractPoints(int points) {
        this.reputation -= points;
        markUpdated();
    }

    public void setReputation(int reputation) {
        this.reputation = reputation;
        markUpdated();
    }
}