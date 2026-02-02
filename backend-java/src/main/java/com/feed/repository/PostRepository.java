package com.feed.repository;

import com.feed.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findTop20ByOrderByCreatedAtDesc();
}
