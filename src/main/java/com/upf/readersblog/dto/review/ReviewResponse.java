package com.upf.readersblog.dto.review;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        Long bookId,
        String bookTitle,
        Long authorId,
        String authorUsername,
        Integer rating,
        String content,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
