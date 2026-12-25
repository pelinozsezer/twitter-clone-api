package com.workintech.twitter_clone_api.controller;

import com.workintech.twitter_clone_api.entity.User;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    // The frontend needs the logged in user's id for tweet requests
    @GetMapping("/me")
    public Map<String, Object> me(@AuthenticationPrincipal User user) {
        return Map.of("id", user.getId(), "email", user.getUsername());
    }
}
