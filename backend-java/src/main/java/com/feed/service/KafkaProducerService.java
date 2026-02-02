package com.feed.service;

import com.feed.model.Post;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, Post> kafka;

    public KafkaProducerService(KafkaTemplate<String, Post> kafka) {
        this.kafka = kafka;
    }

    public void publishPost(Post post) {
        kafka.send("posts", post);
    }
}
