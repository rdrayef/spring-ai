package com.upf.readersblog.service;

import com.upf.readersblog.dto.review.ReviewRequest;
import com.upf.readersblog.dto.review.ReviewResponse;
import com.upf.readersblog.dto.review.ReviewUpdateRequest;
import com.upf.readersblog.entity.Review;
import com.upf.readersblog.entity.User;
import com.upf.readersblog.exception.ResourceNotFoundException;
import com.upf.readersblog.mapper.ReviewMapper;
import com.upf.readersblog.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookService bookService;
    private final AuthenticatedUserService authenticatedUserService;
    private final ReviewMapper reviewMapper;

    public ReviewResponse addReview(ReviewRequest request) {
        User currentUser = authenticatedUserService.getCurrentUser();
        Review review = reviewRepository.findByAuthorIdAndBookId(currentUser.getId(), request.bookId())
                .orElseGet(Review::new);
        review.setAuthor(currentUser);
        review.setBook(bookService.getBook(request.bookId()));
        review.setRating(request.rating());
        review.setContent(request.content());
        return reviewMapper.toDto(reviewRepository.save(review));
    }

    public ReviewResponse updateReview(Long reviewId, ReviewUpdateRequest request) {
        User currentUser = authenticatedUserService.getCurrentUser();
        Review review = getOwnedReview(reviewId, currentUser.getId());
        review.setRating(request.rating());
        review.setContent(request.content());
        return reviewMapper.toDto(reviewRepository.save(review));
    }

    public void deleteReview(Long reviewId) {
        User currentUser = authenticatedUserService.getCurrentUser();
        reviewRepository.delete(getOwnedReview(reviewId, currentUser.getId()));
    }

    public List<ReviewResponse> findByBook(Long bookId) {
        return reviewRepository.findByBookIdOrderByCreatedAtDesc(bookId).stream()
                .map(reviewMapper::toDto)
                .toList();
    }

    private Review getOwnedReview(Long reviewId, Long userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        if (!review.getAuthor().getId().equals(userId)) {
            throw new ResourceNotFoundException("Review not found");
        }
        return review;
    }
}
