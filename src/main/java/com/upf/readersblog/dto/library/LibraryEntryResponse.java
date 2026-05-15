package com.upf.readersblog.dto.library;

import com.upf.readersblog.dto.book.BookResponse;
import com.upf.readersblog.entity.enums.LibraryStatus;

import java.time.LocalDateTime;

public record LibraryEntryResponse(
        Long id,
        BookResponse book,
        LibraryStatus status,
        LocalDateTime updatedAt
) {
}
