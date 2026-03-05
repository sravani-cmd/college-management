package com.ramanasoft.admin.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.ramanasoft.admin.dto.ReviewDTO;
import com.ramanasoft.admin.entity.College;
import com.ramanasoft.admin.entity.Review;
import com.ramanasoft.admin.repository.CollegeRepository;
import com.ramanasoft.admin.repository.ReviewRepository;

import lombok.RequiredArgsConstructor;
@Service("ReviewService")
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CollegeRepository collegeRepository;

    // CREATE
    @Override
    public ReviewDTO createReview(ReviewDTO dto) {

        College college = collegeRepository.findById(dto.getCollegeId())
                .orElseThrow(() -> new RuntimeException("College not found"));

        Review review = new Review();
        review.setCollege(college);
        review.setUserName(dto.getUserName());
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());
        review.setCreatedAt(LocalDateTime.now());

        Review saved = reviewRepository.save(review);

        return mapToDTO(saved);
    }

    // GET ALL
    @Override
    public List<ReviewDTO> getAllReviews() {
        return reviewRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY COLLEGE
    @Override
    public List<ReviewDTO> getReviewsByCollege(Long collegeId) {
        return reviewRepository.findByCollegeId(collegeId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // UPDATE
    @Override
    public ReviewDTO updateReview(Long reviewId, ReviewDTO dto) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setUserName(dto.getUserName());
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        Review updated = reviewRepository.save(review);
        return mapToDTO(updated);
    }

    // DELETE
    @Override
    public void deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
    }

    // DTO MAPPER
    private ReviewDTO mapToDTO(Review review) {
        return new ReviewDTO(
                review.getId(),
                review.getCollege().getId(),
                review.getUserName(),
                review.getRating(),
                review.getComment()
        );
    }
    @Override
    public List<ReviewDTO> searchReviews(
            Long collegeId,
            String userName,
            Double rating,
            LocalDateTime fromDate) {

        return reviewRepository.searchReviews(
                        collegeId,
                        userName,
                        rating,
                        fromDate
                )
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

}
