package com.upf.readersblog.dto.book;

import java.time.LocalDateTime;

public record BookResponse(
        Long id,
        String title,
        String author,
        String genre,
        String description,
        Integer publishedYear,
        String createdByUsername,
        LocalDateTime createdAt
) {
}
