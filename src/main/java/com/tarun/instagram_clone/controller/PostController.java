package com.tarun.instagram_clone.controller;

import com.tarun.instagram_clone.dto.request.PostRequest;
import com.tarun.instagram_clone.dto.response.ApiResponse;
import com.tarun.instagram_clone.dto.response.PostResponse;
import com.tarun.instagram_clone.security.UserPrincipal;
import com.tarun.instagram_clone.services.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")

public class PostController {

    @Autowired
    private PostService postService;

    /**
     * POST /api/posts
     * Creates a new post for the authenticated user.
     */
    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @Valid @RequestBody PostRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        PostResponse response = postService.createPost(request, principal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/posts/{postId}
     * Returns a single post by ID.
     */
    @GetMapping("/{postId}")
    public ResponseEntity<PostResponse> getPost(@PathVariable Long postId) {
        return ResponseEntity.ok(postService.getPost(postId));
    }

    /**
     * DELETE /api/posts/{postId}
     * Deletes a post — only the post owner can do this.
     */
    @DeleteMapping("/{postId}")
    public ResponseEntity<ApiResponse> deletePost(
            @PathVariable Long postId,
            @AuthenticationPrincipal UserPrincipal principal) {
        postService.deletePost(postId, principal);
        return ResponseEntity.ok(ApiResponse.success("Post deleted successfully"));
    }

    /**
     * GET /api/posts/user/{uid}
     * Returns all posts by a specific user, ordered by newest first.
     */
    @GetMapping("/user/{uid}")
    public ResponseEntity<List<PostResponse>> getPostsByUser(@PathVariable Long uid) {
        return ResponseEntity.ok(postService.getPostsByUser(uid));
    }

    /**
     * GET /api/posts/feed
     * Returns posts from users that the authenticated user follows.
     */
    @GetMapping("/feed")
    public ResponseEntity<List<PostResponse>> getFeed(
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(postService.getFeed(principal));
    }
}
