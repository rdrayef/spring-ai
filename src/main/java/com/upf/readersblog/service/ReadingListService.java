package com.upf.readersblog.service;

import com.upf.readersblog.dto.list.ReadingListRequest;
import com.upf.readersblog.dto.list.ReadingListResponse;
import com.upf.readersblog.entity.ReadingList;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.exception.ResourceNotFoundException;
import com.upf.readersblog.mapper.ReadingListMapper;
import com.upf.readersblog.repository.ReadingListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReadingListService {

    private final ReadingListRepository readingListRepository;
    private final AuthenticatedUserService authenticatedUserService;
    private final BookService bookService;
    private final ReadingListMapper readingListMapper;

    public ReadingListResponse create(ReadingListRequest request) {
        ReadingList readingList = new ReadingList();
        readingList.setOwner(authenticatedUserService.getCurrentUser());
        apply(readingList, request);
        return readingListMapper.toDto(readingListRepository.save(readingList));
    }

    public List<ReadingListResponse> getMine() {
        User currentUser = authenticatedUserService.getCurrentUser();
        return readingListRepository.findByOwnerIdOrderByUpdatedAtDesc(currentUser.getId()).stream()
                .map(readingListMapper::toDto)
                .toList();
    }

    public List<ReadingListResponse> getPublicListsByUser(Long userId) {
        return readingListRepository.findByOwnerIdAndIsPublicTrueOrderByUpdatedAtDesc(userId).stream()
                .map(readingListMapper::toDto)
                .toList();
    }

    public ReadingListResponse update(Long id, ReadingListRequest request) {
        ReadingList readingList = getOwnedList(id);
        apply(readingList, request);
        return readingListMapper.toDto(readingListRepository.save(readingList));
    }

    public ReadingListResponse addBook(Long listId, Long bookId) {
        ReadingList readingList = getOwnedList(listId);
        readingList.getBooks().add(bookService.getBook(bookId));
        return readingListMapper.toDto(readingListRepository.save(readingList));
    }

    public ReadingListResponse removeBook(Long listId, Long bookId) {
        ReadingList readingList = getOwnedList(listId);
        readingList.getBooks().removeIf(book -> book.getId().equals(bookId));
        return readingListMapper.toDto(readingListRepository.save(readingList));
    }

    public ReadingListResponse getPublicById(Long listId) {
        return readingListRepository.findByIdAndIsPublicTrue(listId)
                .map(readingListMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Public reading list not found"));
    }

    private ReadingList getOwnedList(Long listId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        ReadingList readingList = readingListRepository.findById(listId)
                .orElseThrow(() -> new ResourceNotFoundException("Reading list not found"));
        if (!readingList.getOwner().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("Reading list not found");
        }
        return readingList;
    }

    private void apply(ReadingList readingList, ReadingListRequest request) {
        readingList.setName(request.name());
        readingList.setDescription(request.description());
        readingList.setPublic(request.isPublic());
    }
}
