package com.upf.readersblog.dto.list;

import com.upf.readersblog.dto.book.BookResponse;

import java.time.LocalDateTime;
import java.util.List;

public record ReadingListResponse(
        Long id,
        String name,
        String description,
        boolean isPublic,
        Long ownerId,
        String ownerUsername,
        List<BookResponse> books,
        LocalDateTime updatedAt
) {
}
