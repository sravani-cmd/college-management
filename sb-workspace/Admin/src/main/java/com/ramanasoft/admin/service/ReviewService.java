package com.ramanasoft.admin.service;

import java.time.LocalDateTime;
import java.util.List;

import com.ramanasoft.admin.dto.ReviewDTO;

public interface ReviewService {

    ReviewDTO createReview(ReviewDTO dto);

    List<ReviewDTO> getAllReviews();

    List<ReviewDTO> getReviewsByCollege(Long collegeId);

    ReviewDTO updateReview(Long reviewId, ReviewDTO dto);

    void deleteReview(Long reviewId);

    // 🔍 SEARCH
    List<ReviewDTO> searchReviews(
            Long collegeId,
            String userName,
            Double rating,
            LocalDateTime fromDate
    );
}
