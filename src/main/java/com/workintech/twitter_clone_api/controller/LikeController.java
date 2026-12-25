package com.workintech.twitter_clone_api.controller;

import com.workintech.twitter_clone_api.entity.User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.workintech.twitter_clone_api.dto.LikeRequest;
import com.workintech.twitter_clone_api.entity.Like;
import com.workintech.twitter_clone_api.service.LikeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;

    @PostMapping("/like")
    public ResponseEntity<Like> likeTweet(@Valid @RequestBody LikeRequest likeRequest,
                                          @AuthenticationPrincipal User user) {
        Like like = likeService.likeTweet(likeRequest, user);
        return ResponseEntity.status(201).body(like);
    }

    @PostMapping("/dislike")
    public ResponseEntity<String> dislikeTweet(@Valid @RequestBody LikeRequest request,
                                               @AuthenticationPrincipal User user) {
        likeService.dislikeTweet(request, user);
        return ResponseEntity.ok("Like removed successfully.");
    }
}
