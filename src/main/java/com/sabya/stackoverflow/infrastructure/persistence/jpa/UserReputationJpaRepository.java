package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.infrastructure.persistence.entity.UserReputationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserReputationJpaRepository extends JpaRepository<UserReputationEntity, Long> {
    
    Optional<UserReputationEntity> findByUserId(Long userId);
}
