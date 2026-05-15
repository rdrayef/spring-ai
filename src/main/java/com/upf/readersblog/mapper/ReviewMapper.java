package com.upf.readersblog.mapper;

import com.upf.readersblog.dto.review.ReviewResponse;
import com.upf.readersblog.entity.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewResponse toDto(Review review) {
        return new ReviewResponse(
                review.getId(),
                review.getBook().getId(),
                review.getBook().getTitle(),
                review.getAuthor().getId(),
                review.getAuthor().getUsername(),
                review.getRating(),
                review.getContent(),
                review.getCreatedAt(),
                review.getUpdatedAt()
        );
    }
}
