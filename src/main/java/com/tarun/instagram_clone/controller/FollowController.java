package com.tarun.instagram_clone.controller;


import com.tarun.instagram_clone.dto.response.ApiResponse;
import com.tarun.instagram_clone.security.UserPrincipal;
import com.tarun.instagram_clone.services.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{uid}/follow")
public class FollowController {

    @Autowired
    private FollowService followService;

    /**
     * POST /api/users/{uid}/follow
     * Authenticated user follows the user with the given uid.
     */
    @PostMapping
    public ResponseEntity<ApiResponse> follow(
            @PathVariable Long uid,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(followService.follow(uid, principal));
    }

    /**
     * DELETE /api/users/{uid}/follow
     * Authenticated user unfollows the user with the given uid.
     */
    @DeleteMapping
    public ResponseEntity<ApiResponse> unfollow(
            @PathVariable Long uid,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(followService.unfollow(uid, principal));
    }

}
