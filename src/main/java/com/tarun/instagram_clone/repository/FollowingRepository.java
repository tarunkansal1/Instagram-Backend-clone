package com.tarun.instagram_clone.repository;

import com.tarun.instagram_clone.entities.Following;
import com.tarun.instagram_clone.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowingRepository extends JpaRepository<Following, Long> {

    boolean existsByFollowerAndFollowing(User follower, User following);

    Optional<Following> findByFollowerAndFollowing(User follower, User following);

    /** All users that 'user' follows */
    @Query("SELECT f.following FROM Following f WHERE f.follower = :user")
    List<User> findFollowingByUser(@Param("user") User user);

    /** All users that follow 'user' */
    @Query("SELECT f.follower FROM Following f WHERE f.following = :user")
    List<User> findFollowersByUser(@Param("user") User user);
}
