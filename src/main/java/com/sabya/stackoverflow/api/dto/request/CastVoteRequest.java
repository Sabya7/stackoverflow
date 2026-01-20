package com.sabya.stackoverflow.api.dto.request;

import com.sabya.stackoverflow.domain.content.PostType;
import com.sabya.stackoverflow.domain.interaction.VoteType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CastVoteRequest {
    @NotNull(message = "Vote type is required")
    private VoteType voteType;

    @NotNull(message = "Voter ID is required")
    private Long voterId;
}