package com.sabya.stackoverflow.infrastructure.cache;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotQuestionCache {
    
    private static final String CACHE_NAME = "hotQuestions";
    
    @Cacheable(value = CACHE_NAME, key = "#sort")
    public List<Long> getHotQuestionIds(String sort) {

        return List.of();
    }
    
    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void invalidate() {

    }
    
    @CacheEvict(value = CACHE_NAME, key = "#sort")
    public void invalidate(String sort) {

    }
}
