package com.tarun.instagram_clone.repository;

import com.tarun.instagram_clone.entities.Comment;
import com.tarun.instagram_clone.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    int countByPost(Post post);
    List<Comment> findByPostOrderByCreatedAtAsc(Post post);
}
