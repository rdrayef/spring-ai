package com.upf.readersblog.repository;

import com.upf.readersblog.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Optional<Review> findByAuthorIdAndBookId(Long authorId, Long bookId);

    List<Review> findByBookIdOrderByCreatedAtDesc(Long bookId);

    List<Review> findTop10ByAuthorIdOrderByUpdatedAtDesc(Long authorId);
}
