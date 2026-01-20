package com.sabya.stackoverflow.domain.event;

import com.sabya.stackoverflow.domain.content.PostType;
import lombok.Getter;

@Getter
public class CommentAddedEvent extends DomainEvent {
    private final Long commentId;
    private final Long postId;
    private final PostType postType;
    private final Long authorId;

    public CommentAddedEvent(Long commentId, Long postId, PostType postType, Long authorId) {
        this.commentId = commentId;
        this.postId = postId;
        this.postType = postType;
        this.authorId = authorId;
    }
}