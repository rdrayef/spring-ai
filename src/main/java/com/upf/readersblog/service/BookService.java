package com.upf.readersblog.service;

import com.upf.readersblog.dto.book.BookRequest;
import com.upf.readersblog.dto.book.BookResponse;
import com.upf.readersblog.entity.Book;
import com.upf.readersblog.exception.ResourceNotFoundException;
import com.upf.readersblog.mapper.BookMapper;
import com.upf.readersblog.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final AuthenticatedUserService authenticatedUserService;

    public BookResponse create(BookRequest request) {
        Book book = new Book();
        apply(book, request);
        book.setCreatedBy(authenticatedUserService.getCurrentUser());
        return bookMapper.toDto(bookRepository.save(book));
    }

    public List<BookResponse> findAll(String query) {
        List<Book> books = (query == null || query.isBlank())
                ? bookRepository.findAll()
                : bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrGenreContainingIgnoreCase(query, query, query);
        return books.stream().map(bookMapper::toDto).toList();
    }

    public BookResponse findById(Long id) {
        return bookMapper.toDto(getBook(id));
    }

    public BookResponse update(Long id, BookRequest request) {
        Book book = getBook(id);
        apply(book, request);
        return bookMapper.toDto(bookRepository.save(book));
    }

    public void delete(Long id) {
        bookRepository.delete(getBook(id));
    }

    public Book getBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    private void apply(Book book, BookRequest request) {
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setGenre(request.genre());
        book.setDescription(request.description());
        book.setPublishedYear(request.publishedYear());
    }
}
