package com.upf.readersblog.controller;

import com.upf.readersblog.dto.post.CommentRequest;
import com.upf.readersblog.dto.post.CommentResponse;
import com.upf.readersblog.dto.post.PostRequest;
import com.upf.readersblog.dto.post.PostResponse;
import com.upf.readersblog.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public PostResponse create(@Valid @RequestBody PostRequest request) {
        return postService.create(request);
    }

    @PostMapping("/{postId}/comments")
    public CommentResponse addComment(@PathVariable Long postId, @Valid @RequestBody CommentRequest request) {
        return postService.addComment(postId, request);
    }

    @GetMapping("/feed")
    public List<PostResponse> feed() {
        return postService.getFeed();
    }
}
