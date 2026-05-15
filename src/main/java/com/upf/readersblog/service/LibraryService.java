package com.upf.readersblog.service;

import com.upf.readersblog.dto.library.LibraryEntryRequest;
import com.upf.readersblog.dto.library.LibraryEntryResponse;
import com.upf.readersblog.entity.LibraryEntry;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.mapper.LibraryMapper;
import com.upf.readersblog.repository.LibraryEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {

    private final LibraryEntryRepository libraryEntryRepository;
    private final BookService bookService;
    private final AuthenticatedUserService authenticatedUserService;
    private final LibraryMapper libraryMapper;

    public LibraryEntryResponse save(LibraryEntryRequest request) {
        User currentUser = authenticatedUserService.getCurrentUser();
        LibraryEntry entry = libraryEntryRepository.findByUserIdAndBookId(currentUser.getId(), request.bookId())
                .orElseGet(LibraryEntry::new);
        entry.setUser(currentUser);
        entry.setBook(bookService.getBook(request.bookId()));
        entry.setStatus(request.status());
        return libraryMapper.toDto(libraryEntryRepository.save(entry));
    }

    public void remove(Long bookId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        libraryEntryRepository.findByUserIdAndBookId(currentUser.getId(), bookId)
                .ifPresent(libraryEntryRepository::delete);
    }

    public List<LibraryEntryResponse> getMyLibrary() {
        User currentUser = authenticatedUserService.getCurrentUser();
        return libraryEntryRepository.findByUserIdOrderByUpdatedAtDesc(currentUser.getId()).stream()
                .map(libraryMapper::toDto)
                .toList();
    }
}
