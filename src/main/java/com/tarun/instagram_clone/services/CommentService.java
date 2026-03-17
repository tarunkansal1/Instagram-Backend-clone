package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.request.CommentRequest;
import com.tarun.instagram_clone.dto.response.CommentResponse;
import com.tarun.instagram_clone.dto.response.UserSummaryResponse;
import com.tarun.instagram_clone.entities.Comment;
import com.tarun.instagram_clone.entities.Post;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.ForbiddenException;
import com.tarun.instagram_clone.exception.ResourceNotFoundException;
import com.tarun.instagram_clone.repository.CommentRepository;
import com.tarun.instagram_clone.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private PostService postService;
    @Autowired
    private UserService userService;

    // ── Add comment ───────────────────────────────────────────────────────
    @Transactional
    public CommentResponse addComment(Long postId, CommentRequest request, UserPrincipal principal) {
        Post post = postService.getPostEntityById(postId);
        User user = userService.getCurrentUserEntity(principal);

        Comment comment = Comment.builder()
                .post(post)
                .user(user)
                .content(request.getContent())
                .build();

        Comment saved = commentRepository.save(comment);
        return toResponse(saved);
    }

    // ── Delete comment (owner or post owner may delete) ───────────────────
    @Transactional
    public void deleteComment(Long commentId, UserPrincipal principal) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment", "commentid", commentId));

        boolean isCommentOwner = comment.getUser().getUid().equals(principal.getUid());
        boolean isPostOwner    = comment.getPost().getUser().getUid().equals(principal.getUid());

        if (!isCommentOwner && !isPostOwner) {
            throw new ForbiddenException("You are not allowed to delete this comment");
        }

        commentRepository.delete(comment);
    }

    // ── Get all comments for a post ───────────────────────────────────────
    @Transactional(readOnly = true)
    public List<CommentResponse> getCommentsByPost(Long postId) {
        Post post = postService.getPostEntityById(postId);
        return commentRepository.findByPostOrderByCreatedAtAsc(post)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ── Mapper ────────────────────────────────────────────────────────────
    private CommentResponse toResponse(Comment comment) {
        return CommentResponse.builder()
                .commentid(comment.getCommentid())
                .user(UserSummaryResponse.builder()
                        .uid(comment.getUser().getUid())
                        .uname(comment.getUser().getUname())
                        .build())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
