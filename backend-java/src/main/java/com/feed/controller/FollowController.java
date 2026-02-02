package com.feed.controller;

import com.feed.model.Follow;
import com.feed.repository.FollowRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/follow")
public class FollowController {

    private final FollowRepository repo;

    public FollowController(FollowRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Follow follow(@RequestBody Follow follow) {
        return repo.save(follow);
    }
}
