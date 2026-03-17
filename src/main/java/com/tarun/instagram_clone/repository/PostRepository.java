package com.tarun.instagram_clone.repository;

import com.tarun.instagram_clone.entities.Post;
import com.tarun.instagram_clone.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUserOrderByCreatedAtDesc(User user);

    /**
     * Feed query: fetch posts from all users that currentUser follows,
     * ordered by newest first.
     */
    @Query("""
            SELECT p FROM Post p
            WHERE p.user.uid IN (
                SELECT f.following.uid FROM Following f
                WHERE f.follower.uid = :userId
            )
            ORDER BY p.createdAt DESC
           """)
    List<Post> findFeedForUser(@Param("userId") Long userId);
}
