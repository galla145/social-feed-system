package com.feed.model;

import jakarta.persistence.*;

@Entity
public class Follow {

    @Id
    @GeneratedValue
    private Long id;

    private Long followerId;
    private Long followeeId;
}
