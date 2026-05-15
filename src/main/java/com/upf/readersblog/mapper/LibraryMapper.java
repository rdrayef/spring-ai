package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.library.LibraryEntryResponse;
import com.upf.readersblog.entity.LibraryEntry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LibraryMapper {

    private final BookMapper bookMapper;

    public LibraryEntryResponse toDto(LibraryEntry entry) {
        return new LibraryEntryResponse(
                entry.getId(),
                bookMapper.toDto(entry.getBook()),
                entry.getStatus(),
                entry.getUpdatedAt()
        );
    }
}
