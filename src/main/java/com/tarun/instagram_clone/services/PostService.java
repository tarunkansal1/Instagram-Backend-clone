package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.request.PostRequest;
import com.tarun.instagram_clone.dto.response.PostResponse;
import com.tarun.instagram_clone.dto.response.UserSummaryResponse;
import com.tarun.instagram_clone.entities.Post;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.ForbiddenException;
import com.tarun.instagram_clone.exception.ResourceNotFoundException;
import com.tarun.instagram_clone.repository.CommentRepository;
import com.tarun.instagram_clone.repository.LikeRepository;
import com.tarun.instagram_clone.repository.PostRepository;
import com.tarun.instagram_clone.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;
    @Autowired
    private LikeRepository likeRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private CommentRepository commentRepository;

    // ── Create post ───────────────────────────────────────────────────────
    @Transactional
    public PostResponse createPost(PostRequest request, UserPrincipal principal) {
        User user = userService.getCurrentUserEntity(principal);

        Post post = Post.builder()
                .user(user)
                .imageUrl(request.getImageUrl())
                .caption(request.getCaption())
                .build();

        Post saved = postRepository.save(post);
        return toResponse(saved);
    }

    // ── Get single post ───────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public PostResponse getPost(Long postId) {
        Post post = getPostEntityById(postId);
        return toResponse(post);
    }

    // ── Delete post (only owner) ──────────────────────────────────────────
    @Transactional
    public void deletePost(Long postId, UserPrincipal principal) {
        Post post = getPostEntityById(postId);

        if (!post.getUser().getUid().equals(principal.getUid())) {
            throw new ForbiddenException("You are not allowed to delete this post");
        }

        postRepository.delete(post);
    }

    // ── Get all posts by a user ───────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<PostResponse> getPostsByUser(Long uid) {
        User user = userService.getUserEntityById(uid);
        return postRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ── Feed: posts from followed users, newest first ─────────────────────
    @Transactional(readOnly = true)
    public List<PostResponse> getFeed(UserPrincipal principal) {
        return postRepository.findFeedForUser(principal.getUid())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ── Package-private: used by Like/Comment services ────────────────────
    Post getPostEntityById(Long postId) {
        return postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "postid", postId));
    }

    // ── Mapper ────────────────────────────────────────────────────────────
    PostResponse toResponse(Post post) {
        long likeCount = likeRepository.countByPost(post);
        int commentCount = commentRepository.countByPost(post);

        return PostResponse.builder()
                .postid(post.getPostid())
                .user(UserSummaryResponse.builder()
                        .uid(post.getUser().getUid())
                        .uname(post.getUser().getUname())
                        .build())
                .imageUrl(post.getImageUrl())
                .caption(post.getCaption())
                .createdAt(post.getCreatedAt())
                .likeCount(likeCount)
                .commentCount(commentCount)
                .build();
    }
}
