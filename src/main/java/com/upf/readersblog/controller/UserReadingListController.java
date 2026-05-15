package com.upf.readersblog.controller;

import com.upf.readersblog.dto.list.ReadingListResponse;
import com.upf.readersblog.service.ReadingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserReadingListController {

    private final ReadingListService readingListService;

    @GetMapping("/{userId}/lists/public")
    public List<ReadingListResponse> publicLists(@PathVariable Long userId) {
        return readingListService.getPublicListsByUser(userId);
    }
}
