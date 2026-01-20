package com.sabya.stackoverflow.application.command.tag;

import com.sabya.stackoverflow.domain.knowledge.Tag;
import com.sabya.stackoverflow.infrastructure.persistence.entity.QuestionEntity;
import com.sabya.stackoverflow.infrastructure.persistence.entity.TagEntity;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.QuestionJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.jpa.TagJpaRepository;
import com.sabya.stackoverflow.infrastructure.persistence.mapper.TagMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagCommandService {

    private final TagJpaRepository tagRepository;
    private final QuestionJpaRepository questionRepository;
    private final TagMapper tagMapper;

    @Transactional
    public void addTagToQuestion(AddTagCommand command) {
        TagEntity tagEntity = tagRepository.findByName(command.getTagName())
                .orElseGet(() -> {
                    Tag tag = Tag.create(command.getTagName(), "");
                    TagEntity newTag = tagMapper.toEntity(tag);
                    return tagRepository.save(newTag);
                });

        QuestionEntity question = questionRepository.findByIdAndDeletedFalse(command.getQuestionId())
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        if (!question.getTags().contains(command.getTagName())) {
            question.getTags().add(command.getTagName());
            questionRepository.save(question);

            tagEntity.setUsageCount(tagEntity.getUsageCount() + 1);
            tagRepository.save(tagEntity);
        }
    }

    @Transactional
    public void removeTagFromQuestion(Long questionId, String tagName) {
        QuestionEntity question = questionRepository.findByIdAndDeletedFalse(questionId)
                .orElseThrow(() -> new IllegalArgumentException("Question not found"));

        if (question.getTags().remove(tagName)) {
            questionRepository.save(question);

            tagRepository.findByName(tagName)
                    .ifPresent(tag -> {
                        if (tag.getUsageCount() > 0) {
                            tag.setUsageCount(tag.getUsageCount() - 1);
                            tagRepository.save(tag);
                        }
                    });
        }
    }

    @Transactional
    public void createTag(String name, String description) {
        if (tagRepository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("Tag already exists");
        }

        Tag tag = Tag.create(name, description);
        TagEntity entity = tagMapper.toEntity(tag);
        tagRepository.save(entity);
    }
}