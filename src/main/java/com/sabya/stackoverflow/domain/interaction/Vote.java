package com.sabya.stackoverflow.domain.interaction;

import com.sabya.stackoverflow.domain.BaseEntity;
import com.sabya.stackoverflow.domain.content.PostType;
import lombok.Getter;

@Getter
public class Vote extends BaseEntity {
    private Long voterId;
    private Long postId;
    private PostType postType;
    private VoteType voteType;

    private Vote() {
    }

    public static Vote create(Long voterId, Long postId, PostType postType, VoteType voteType) {
        Vote vote = new Vote();
        vote.voterId = voterId;
        vote.postId = postId;
        vote.postType = postType;
        vote.voteType = voteType;
        return vote;
    }

    public void changeVote(VoteType newVoteType) {
        if (this.voteType == newVoteType) {
            throw new IllegalStateException("Vote is already " + newVoteType);
        }
        this.voteType = newVoteType;
        markUpdated();
    }
}