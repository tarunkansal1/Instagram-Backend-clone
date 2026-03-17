package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.response.LikeResponse;
import com.tarun.instagram_clone.entities.Like;
import com.tarun.instagram_clone.entities.Post;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.ConflictException;
import com.tarun.instagram_clone.exception.ResourceNotFoundException;
import com.tarun.instagram_clone.repository.LikeRepository;
import com.tarun.instagram_clone.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;
    @Autowired
    private PostService postService;
    @Autowired
    private UserService userService;

    // ── Like a post ───────────────────────────────────────────────────────
    @Transactional
    public LikeResponse likePost(Long postId, UserPrincipal principal) {
        Post post = postService.getPostEntityById(postId);
        User user = userService.getCurrentUserEntity(principal);

        if (likeRepository.existsByPostAndUser(post, user)) {
            throw new ConflictException("You have already liked this post");
        }

        Like like = Like.builder().post(post).user(user).build();
        likeRepository.save(like);

        long totalLikes = likeRepository.countByPost(post);
        return LikeResponse.builder()
                .postid(postId)
                .totalLikes(totalLikes)
                .message("Post liked successfully")
                .build();
    }

    // ── Unlike a post ─────────────────────────────────────────────────────
    @Transactional
    public LikeResponse unlikePost(Long postId, UserPrincipal principal) {
        Post post = postService.getPostEntityById(postId);
        User user = userService.getCurrentUserEntity(principal);

        Like like = likeRepository.findByPostAndUser(post, user)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "You have not liked post with id: " + postId));

        likeRepository.delete(like);

        long totalLikes = likeRepository.countByPost(post);
        return LikeResponse.builder()
                .postid(postId)
                .totalLikes(totalLikes)
                .message("Post unliked successfully")
                .build();
    }

    // ── Get total like count ──────────────────────────────────────────────
    @Transactional(readOnly = true)
    public LikeResponse getLikeCount(Long postId) {
        Post post = postService.getPostEntityById(postId);
        long totalLikes = likeRepository.countByPost(post);
        return LikeResponse.builder()
                .postid(postId)
                .totalLikes(totalLikes)
                .message("Like count retrieved")
                .build();
    }
}