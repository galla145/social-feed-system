package com.feed.service;

import com.feed.model.Post;
import com.feed.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {

    private final PostRepository repo;

    public FeedService(PostRepository repo) {
        this.repo = repo;
    }

    public List<Post> getFeed(Long userId) {
        return repo.findTop20ByOrderByCreatedAtDesc();
    }
}
