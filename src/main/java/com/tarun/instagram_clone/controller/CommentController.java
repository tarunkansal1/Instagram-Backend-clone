package com.tarun.instagram_clone.controller;

import com.tarun.instagram_clone.dto.request.CommentRequest;
import com.tarun.instagram_clone.dto.response.ApiResponse;
import com.tarun.instagram_clone.dto.response.CommentResponse;
import com.tarun.instagram_clone.security.UserPrincipal;
import com.tarun.instagram_clone.services.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * POST /api/posts/{postId}/comments
     * Adds a comment to a post.
     */
    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentResponse> addComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        CommentResponse response = commentService.addComment(postId, request, principal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/posts/{postId}/comments
     * Returns all comments for a post (oldest first).
     */
    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentResponse>> getComments(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPost(postId));
    }

    /**
     * DELETE /api/comments/{commentId}
     * Deletes a comment. Allowed for the comment owner or the post owner.
     */
    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<ApiResponse> deleteComment(
            @PathVariable Long commentId,
            @AuthenticationPrincipal UserPrincipal principal) {
        commentService.deleteComment(commentId, principal);
        return ResponseEntity.ok(ApiResponse.success("Comment deleted successfully"));
    }
}
