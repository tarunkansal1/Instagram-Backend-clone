package com.tarun.instagram_clone.controller;

import com.tarun.instagram_clone.dto.response.LikeResponse;
import com.tarun.instagram_clone.security.UserPrincipal;
import com.tarun.instagram_clone.services.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts/{postId}/likes")
public class LikeController {

    @Autowired
    private LikeService likeService;

    /**
     * POST /api/posts/{postId}/likes
     * Likes a post. Returns 409 if already liked.
     */
    @PostMapping
    public ResponseEntity<LikeResponse> likePost(
            @PathVariable Long postId,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(likeService.likePost(postId, principal));
    }

    /**
     * DELETE /api/posts/{postId}/likes
     * Unlikes a previously liked post.
     */
    @DeleteMapping
    public ResponseEntity<LikeResponse> unlikePost(
            @PathVariable Long postId,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(likeService.unlikePost(postId, principal));
    }

    /**
     * GET /api/posts/{postId}/likes
     * Returns the total number of likes for a post.
     */
    @GetMapping
    public ResponseEntity<LikeResponse> getLikeCount(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.getLikeCount(postId));
    }
}
