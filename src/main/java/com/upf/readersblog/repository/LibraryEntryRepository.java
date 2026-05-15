package com.upf.readersblog.repository;

import com.upf.readersblog.entity.LibraryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntry, Long> {

    Optional<LibraryEntry> findByUserIdAndBookId(Long userId, Long bookId);

    List<LibraryEntry> findByUserIdOrderByUpdatedAtDesc(Long userId);

    List<LibraryEntry> findByUserIdAndStatusOrderByUpdatedAtDesc(Long userId, com.upf.readersblog.entity.enums.LibraryStatus status);
}
