package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.post.CommentResponse;
import com.upf.readersblog.dto.post.PostResponse;
import com.upf.readersblog.entity.Post;
import com.upf.readersblog.entity.PostComment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PostMapper {

    private final BookMapper bookMapper;

    public PostResponse toDto(Post post, List<PostComment> comments) {
        return new PostResponse(
                post.getId(),
                post.getAuthor().getId(),
                post.getAuthor().getUsername(),
                post.getContent(),
                post.getBook() != null ? bookMapper.toDto(post.getBook()) : null,
                post.getCreatedAt(),
                comments.stream().map(this::toCommentDto).toList()
        );
    }

    public CommentResponse toCommentDto(PostComment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getAuthor().getId(),
                comment.getAuthor().getUsername(),
                comment.getContent(),
                comment.getCreatedAt()
        );
    }
}
