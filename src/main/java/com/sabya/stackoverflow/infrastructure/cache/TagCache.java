package com.sabya.stackoverflow.infrastructure.cache;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagCache {
    
    private static final String TAG_QUESTIONS_CACHE = "tagQuestions";
    private static final String POPULAR_TAGS_CACHE = "popularTags";
    
    @Cacheable(value = TAG_QUESTIONS_CACHE, key = "#tagName")
    public List<Long> getQuestionIdsByTag(String tagName) {

        return List.of();
    }
    
    @CacheEvict(value = TAG_QUESTIONS_CACHE, key = "#tagName")
    public void invalidateTag(String tagName) {

    }
    
    @CacheEvict(value = TAG_QUESTIONS_CACHE, allEntries = true)
    public void invalidateAllTags() {

    }
    
    @Cacheable(value = POPULAR_TAGS_CACHE)
    public List<String> getPopularTags() {

        return List.of();
    }
    
    @CacheEvict(value = POPULAR_TAGS_CACHE)
    public void invalidatePopularTags() {

    }
}
