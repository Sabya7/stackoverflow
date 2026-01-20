package com.sabya.stackoverflow.application.command.vote;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.domain.interaction.VoteType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CastVoteCommand {
    @NotNull(message = "Post ID is required")
    private Long postId;

    @NotNull(message = "Post type is required")
    private PostType postType;

    @NotNull(message = "Vote type is required")
    private VoteType voteType;

    @NotNull(message = "Voter ID is required")
    private Long voterId;
}