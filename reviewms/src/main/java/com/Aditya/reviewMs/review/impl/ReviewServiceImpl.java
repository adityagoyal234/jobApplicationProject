package com.Aditya.reviewMs.review.impl;

import com.Aditya.reviewMs.review.Review;
import com.Aditya.reviewMs.review.ReviewRepository;
import com.Aditya.reviewMs.review.ReviewService;
import com.Aditya.reviewMs.review.event.ReviewCreatedEvent;
import com.Aditya.reviewMs.review.producer.ReviewEventProducer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewEventProducer reviewEventProducer;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             ReviewEventProducer reviewEventProducer) {
        this.reviewRepository = reviewRepository;
        this.reviewEventProducer = reviewEventProducer;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public boolean addReview(Long companyId, Review review) {
        if (companyId != null) {
            review.setCompanyId(companyId);

            Review savedReview = reviewRepository.save(review);

            ReviewCreatedEvent event = new ReviewCreatedEvent();
            event.setReviewId(savedReview.getId());
            event.setCompanyId(savedReview.getCompanyId());
            event.setTitle(savedReview.getTitle());
            event.setDescription(savedReview.getDescription());
            event.setRating(savedReview.getRating());

            reviewEventProducer.sendReviewCreatedEvent(event);

            return true;
        }
        return false;
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId).orElse(null);
    }

    @Override
    public boolean deleteReviewById(Long reviewId) {
        Review review = reviewRepository.findById(reviewId).orElse(null);
        if (review != null) {
            reviewRepository.delete(review);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateReview(Long reviewId, Review updatedReview) {
        Review review = reviewRepository.findById(reviewId).orElse(null);
        if (review != null) {
            review.setDescription(updatedReview.getDescription());
            review.setTitle(updatedReview.getTitle());
            review.setRating(updatedReview.getRating());
            reviewRepository.save(review);
            return true;
        }
        return false;
    }
}