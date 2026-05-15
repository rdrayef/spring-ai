package com.upf.readersblog.controller;

import com.upf.readersblog.dto.list.AddBookToListRequest;
import com.upf.readersblog.dto.list.ReadingListRequest;
import com.upf.readersblog.dto.list.ReadingListResponse;
import com.upf.readersblog.service.ReadingListService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/lists")
@RequiredArgsConstructor
public class ReadingListController {

    private final ReadingListService readingListService;

    @PostMapping
    public ReadingListResponse create(@Valid @RequestBody ReadingListRequest request) {
        return readingListService.create(request);
    }

    @GetMapping("/me")
    public List<ReadingListResponse> mine() {
        return readingListService.getMine();
    }

    @PutMapping("/{listId}")
    public ReadingListResponse update(@PathVariable Long listId, @Valid @RequestBody ReadingListRequest request) {
        return readingListService.update(listId, request);
    }

    @PostMapping("/{listId}/books")
    public ReadingListResponse addBook(@PathVariable Long listId, @Valid @RequestBody AddBookToListRequest request) {
        return readingListService.addBook(listId, request.bookId());
    }

    @DeleteMapping("/{listId}/books/{bookId}")
    public ReadingListResponse removeBook(@PathVariable Long listId, @PathVariable Long bookId) {
        return readingListService.removeBook(listId, bookId);
    }

    @GetMapping("/public/{listId}")
    public ReadingListResponse getPublicList(@PathVariable Long listId) {
        return readingListService.getPublicById(listId);
    }
}
