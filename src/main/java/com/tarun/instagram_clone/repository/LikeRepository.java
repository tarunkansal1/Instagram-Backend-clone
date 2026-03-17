package com.tarun.instagram_clone.repository;

import com.tarun.instagram_clone.entities.Like;
import com.tarun.instagram_clone.entities.Post;
import com.tarun.instagram_clone.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {

    boolean existsByPostAndUser(Post post, User user);

    Optional<Like> findByPostAndUser(Post post, User user);

    long countByPost(Post post);
}