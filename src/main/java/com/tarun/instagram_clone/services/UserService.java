package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.response.UserResponse;
import com.tarun.instagram_clone.dto.response.UserSummaryResponse;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.ResourceNotFoundException;
import com.tarun.instagram_clone.repository.FollowingRepository;
import com.tarun.instagram_clone.repository.UserRepository;
import com.tarun.instagram_clone.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FollowingRepository followingRepository;


    /*Get Entities - Tobe used internally by services*/
    @Transactional(readOnly = true)
    public User getUserEntityById(Long uid){
        return userRepository.findById(uid)
                .orElseThrow(() -> new ResourceNotFoundException("User","uid",uid));
    }

    @Transactional(readOnly = true)
    public User getCurrentUserEntity(UserPrincipal principal) {
        return getUserEntityById(principal.getUid());
    }

    // ── Get user profile ──────────────────────────────────────────────────
    @Transactional(readOnly = true)
    public UserResponse getUserProfile(Long uid) {
        User user = getUserEntityById(uid);

        int followerCount  = followingRepository.findFollowersByUser(user).size();
        int followingCount = followingRepository.findFollowingByUser(user).size();
        int postCount      = user.getPosts().size();

        return UserResponse.builder()
                .uid(user.getUid())
                .uname(user.getUname())
                .uemail(user.getUemail())
                .postCount(postCount)
                .followerCount(followerCount)
                .followingCount(followingCount)
                .build();
    }

    // ── Get followers of a user ───────────────────────────────────────────
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getFollowers(Long uid) {
        User user = getUserEntityById(uid);
        return followingRepository.findFollowersByUser(user)
                .stream()
                .map(u -> UserSummaryResponse.builder()
                        .uid(u.getUid())
                        .uname(u.getUname())
                        .build())
                .collect(Collectors.toList());
    }

    // ── Get users that uid is following ───────────────────────────────────
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getFollowing(Long uid) {
        User user = getUserEntityById(uid);
        return followingRepository.findFollowingByUser(user)
                .stream()
                .map(u -> UserSummaryResponse.builder()
                        .uid(u.getUid())
                        .uname(u.getUname())
                        .build())
                .collect(Collectors.toList());
    }
}
