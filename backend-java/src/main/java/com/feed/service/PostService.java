package com.feed.service;

import com.feed.model.Post;
import com.feed.repository.PostRepository;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository repo;
    private final KafkaProducerService kafka;

    public PostService(PostRepository repo, KafkaProducerService kafka) {
        this.repo = repo;
        this.kafka = kafka;
    }

    public Post createPost(Post post) {
        Post saved = repo.save(post);
        kafka.publishPost(saved);
        return saved;
    }
}
