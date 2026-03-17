package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.response.ApiResponse;
import com.tarun.instagram_clone.dto.response.UserSummaryResponse;
import com.tarun.instagram_clone.entities.Following;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.BadRequestException;
import com.tarun.instagram_clone.exception.ConflictException;
import com.tarun.instagram_clone.exception.ResourceNotFoundException;
import com.tarun.instagram_clone.repository.FollowingRepository;
import com.tarun.instagram_clone.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FollowService {

    @Autowired
    private FollowingRepository followingRepository;
    @Autowired
    private UserService userService;

    // ── Follow a user ─────────────────────────────────────────────────────
    @Transactional
    public ApiResponse follow(Long targetUserId, UserPrincipal principal) {
        if (targetUserId.equals(principal.getUid())) {
            throw new BadRequestException("You cannot follow yourself");
        }

        User follower  = userService.getCurrentUserEntity(principal);
        User following = userService.getUserEntityById(targetUserId);

        if (followingRepository.existsByFollowerAndFollowing(follower, following)) {
            throw new ConflictException("You are already following this user");
        }

        Following follow = Following.builder()
                .follower(follower)
                .following(following)
                .build();

        followingRepository.save(follow);
        return ApiResponse.success("You are now following @" + following.getUname());
    }

    // ── Unfollow a user ───────────────────────────────────────────────────
    @Transactional
    public ApiResponse unfollow(Long targetUserId, UserPrincipal principal) {
        if (targetUserId.equals(principal.getUid())) {
            throw new BadRequestException("You cannot unfollow yourself");
        }

        User follower  = userService.getCurrentUserEntity(principal);
        User following = userService.getUserEntityById(targetUserId);

        Following follow = followingRepository.findByFollowerAndFollowing(follower, following)
                .orElseThrow(() ->
                        new ResourceNotFoundException("You are not following user with id: " + targetUserId));

        followingRepository.delete(follow);
        return ApiResponse.success("You have unfollowed @" + following.getUname());
    }

    // ── Get followers of a user ───────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getFollowers(Long uid) {
        return userService.getFollowers(uid);
    }

    // ── Get users that uid follows ────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getFollowing(Long uid) {
        return userService.getFollowing(uid);
    }
}
