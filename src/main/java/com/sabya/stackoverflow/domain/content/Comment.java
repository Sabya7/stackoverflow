package com.sabya.stackoverflow.domain.content;

import com.sabya.stackoverflow.domain.BaseEntity;
import lombok.Getter;

@Getter
public class Comment extends BaseEntity {
    private String body;
    private Long postId;
    private PostType postType;
    private Long authorId;
    private boolean deleted;

    private Comment() {
        this.deleted = false;
    }

    public static Comment create(String body, Long postId, PostType postType, Long authorId) {
        Comment comment = new Comment();
        comment.body = validateBody(body);
        comment.postId = postId;
        comment.postType = postType;
        comment.authorId = authorId;
        return comment;
    }

    private static String validateBody(String body) {
        if (body == null || body.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment body cannot be empty");
        }
        if (body.length() > 500) {
            throw new IllegalArgumentException("Comment cannot exceed 500 characters");
        }
        return body.trim();
    }

    public void update(String body) {
        this.body = validateBody(body);
        markUpdated();
    }

    public void delete() {
        this.deleted = true;
        markUpdated();
    }

}