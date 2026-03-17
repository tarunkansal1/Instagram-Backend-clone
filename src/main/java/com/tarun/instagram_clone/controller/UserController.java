package com.tarun.instagram_clone.controller;

import com.tarun.instagram_clone.dto.response.UserResponse;
import com.tarun.instagram_clone.dto.response.UserSummaryResponse;
import com.tarun.instagram_clone.security.UserPrincipal;
import com.tarun.instagram_clone.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * GET /api/users/me
     * Returns the profile of the currently authenticated user.
     */
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMyProfile(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(userService.getUserProfile(principal.getUid()));
    }

    /**
     * GET /api/users/{uid}
     * Returns a user's public profile by ID.
     */
    @GetMapping("/{uid}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable Long uid) {
        return ResponseEntity.ok(userService.getUserProfile(uid));
    }

    /**
     * GET /api/users/{uid}/followers
     * Returns all users who follow the specified user.
     */
    @GetMapping("/{uid}/followers")
    public ResponseEntity<List<UserSummaryResponse>> getFollowers(@PathVariable Long uid) {
        return ResponseEntity.ok(userService.getFollowers(uid));
    }

    /**
     * GET /api/users/{uid}/following
     * Returns all users that the specified user follows.
     */
    @GetMapping("/{uid}/following")
    public ResponseEntity<List<UserSummaryResponse>> getFollowing(@PathVariable Long uid) {
        return ResponseEntity.ok(userService.getFollowing(uid));
    }
}
