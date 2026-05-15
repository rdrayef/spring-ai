package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.book.BookResponse;
import com.upf.readersblog.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookResponse toDto(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getDescription(),
                book.getPublishedYear(),
                book.getCreatedBy() != null ? book.getCreatedBy().getUsername() : null,
                book.getCreatedAt()
        );
    }
}
