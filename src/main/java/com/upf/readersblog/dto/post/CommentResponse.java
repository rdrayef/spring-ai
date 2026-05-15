package com.upf.readersblog.dto.post;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        Long authorId,
        String authorUsername,
        String content,
        LocalDateTime createdAt
) {
}
