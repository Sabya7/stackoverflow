package com.sabya.stackoverflow.infrastructure.persistence.jpa;

import com.sabya.stackoverflow.infrastructure.persistence.entity.TagEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TagJpaRepository extends JpaRepository<TagEntity, Long> {

    Optional<TagEntity> findByName(String name);

    List<TagEntity> findByNameIn(List<String> names);

    Page<TagEntity> findByOrderByUsageCountDesc(Pageable pageable);

    @Query("SELECT t FROM TagEntity t WHERE t.name LIKE %:pattern% ORDER BY t.usageCount DESC")
    List<TagEntity> searchByName(@Param("pattern") String pattern);
}