package com.sabya.stackoverflow.domain.event;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.domain.interaction.VoteType;
import lombok.Getter;

@Getter
public class VoteCastEvent extends DomainEvent {
    private final Long voteId;
    private final Long postId;
    private final PostType postType;
    private final VoteType voteType;
    private final Long voterId;
    private final Long postAuthorId;
    private final Integer newScore;

    public VoteCastEvent(Long voteId, Long postId, PostType postType, VoteType voteType,
                         Long voterId, Long postAuthorId, Integer newScore) {
        this.voteId = voteId;
        this.postId = postId;
        this.postType = postType;
        this.voteType = voteType;
        this.voterId = voterId;
        this.postAuthorId = postAuthorId;
        this.newScore = newScore;
    }
}