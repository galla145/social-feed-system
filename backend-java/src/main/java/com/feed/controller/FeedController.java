package com.feed.controller;

import com.feed.model.Post;
import com.feed.service.FeedService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feed")
public class FeedController {

    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }

    @GetMapping("/{userId}")
    public List<Post> getFeed(@PathVariable Long userId) {
        return feedService.getFeed(userId);
    }
}
