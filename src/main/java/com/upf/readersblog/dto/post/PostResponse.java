package com.upf.readersblog.dto.post;

import com.upf.readersblog.dto.book.BookResponse;

import java.time.LocalDateTime;
import java.util.List;

public record PostResponse(
        Long id,
        Long authorId,
        String authorUsername,
        String content,
        BookResponse book,
        LocalDateTime createdAt,
        List<CommentResponse> comments
) {
}
