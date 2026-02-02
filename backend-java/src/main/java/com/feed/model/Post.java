package com.feed.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Post {

    @Id
    @GeneratedValue
    private Long id;

    private Long userId;
    private String content;
    private Instant createdAt = Instant.now();

    // getters & setters
}
