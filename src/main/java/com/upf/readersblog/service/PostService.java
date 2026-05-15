package com.upf.readersblog.service;

import com.upf.readersblog.dto.post.CommentRequest;
import com.upf.readersblog.dto.post.CommentResponse;
import com.upf.readersblog.dto.post.PostRequest;
import com.upf.readersblog.dto.post.PostResponse;
import com.upf.readersblog.entity.Post;
import com.upf.readersblog.entity.PostComment;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.exception.ResourceNotFoundException;
import com.upf.readersblog.mapper.PostMapper;
import com.upf.readersblog.repository.PostCommentRepository;
import com.upf.readersblog.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final PostCommentRepository postCommentRepository;
    private final AuthenticatedUserService authenticatedUserService;
    private final BookService bookService;
    private final PostMapper postMapper;

    public PostResponse create(PostRequest request) {
        Post post = new Post();
        post.setAuthor(authenticatedUserService.getCurrentUser());
        post.setContent(request.content());
        if (request.bookId() != null) {
            post.setBook(bookService.getBook(request.bookId()));
        }
        Post savedPost = postRepository.save(post);
        return postMapper.toDto(savedPost, List.of());
    }

    public CommentResponse addComment(Long postId, CommentRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        PostComment comment = new PostComment();
        comment.setPost(post);
        comment.setAuthor(authenticatedUserService.getCurrentUser());
        comment.setContent(request.content());
        return postMapper.toCommentDto(postCommentRepository.save(comment));
    }

    public List<PostResponse> getFeed() {
        User currentUser = authenticatedUserService.getCurrentUser();
        List<Long> authorIds = new ArrayList<>(currentUser.getFollowing().stream().map(User::getId).toList());
        authorIds.add(currentUser.getId());
        return postRepository.findByAuthorIdInOrderByCreatedAtDesc(authorIds).stream()
                .map(post -> postMapper.toDto(post, postCommentRepository.findByPostIdOrderByCreatedAtAsc(post.getId())))
                .toList();
    }
}
