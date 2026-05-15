package com.upf.readersblog.controller;

import com.upf.readersblog.dto.library.LibraryEntryRequest;
import com.upf.readersblog.dto.library.LibraryEntryResponse;
import com.upf.readersblog.service.LibraryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;

    @PostMapping
    public LibraryEntryResponse save(@Valid @RequestBody LibraryEntryRequest request) {
        return libraryService.save(request);
    }

    @DeleteMapping
    public void remove(@RequestParam Long bookId) {
        libraryService.remove(bookId);
    }

    @GetMapping
    public List<LibraryEntryResponse> myLibrary() {
        return libraryService.getMyLibrary();
    }
}
