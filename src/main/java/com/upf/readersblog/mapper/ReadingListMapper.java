package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.list.ReadingListResponse;
import com.upf.readersblog.entity.ReadingList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ReadingListMapper {

    private final BookMapper bookMapper;

    public ReadingListResponse toDto(ReadingList readingList) {
        return new ReadingListResponse(
                readingList.getId(),
                readingList.getName(),
                readingList.getDescription(),
                readingList.isPublic(),
                readingList.getOwner().getId(),
                readingList.getOwner().getUsername(),
                readingList.getBooks().stream().map(bookMapper::toDto).collect(Collectors.toList()),
                readingList.getUpdatedAt()
        );
    }
}
