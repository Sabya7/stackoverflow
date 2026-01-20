package com.sabya.stackoverflow.api.controller;

import com.sabya.stackoverflow.api.dto.request.CastVoteRequest;
import com.sabya.stackoverflow.application.command.vote.CastVoteCommand;
import com.sabya.stackoverflow.application.command.vote.VoteCommandService;
import com.sabya.stackoverflow.domain.content.PostType;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VoteController {

    private final VoteCommandService voteService;

    @PostMapping("/questions/{questionId}/votes")
    public ResponseEntity<Void> voteOnQuestion(
            @PathVariable Long questionId,
            @Valid @RequestBody CastVoteRequest request) {
        CastVoteCommand command = new CastVoteCommand();
        command.setPostId(questionId);
        command.setPostType(PostType.QUESTION);
        command.setVoteType(request.getVoteType());
        command.setVoterId(request.getVoterId());

        voteService.castVote(command);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/answers/{answerId}/votes")
    public ResponseEntity<Void> voteOnAnswer(
            @PathVariable Long answerId,
            @Valid @RequestBody CastVoteRequest request) {
        CastVoteCommand command = new CastVoteCommand();
        command.setPostId(answerId);
        command.setPostType(PostType.ANSWER);
        command.setVoteType(request.getVoteType());
        command.setVoterId(request.getVoterId());

        voteService.castVote(command);
        return ResponseEntity.noContent().build();
    }
}