package com.ramanasoft.admin.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ramanasoft.admin.dto.ReviewDTO;
import com.ramanasoft.admin.service.ReviewService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/reviews")
@RequiredArgsConstructor
public class AdminReviewController {

    private final ReviewService reviewService;

 // CREATE REVIEW
    @PostMapping
    public ResponseEntity<ReviewDTO> createReview(
            @Valid @RequestBody ReviewDTO dto) {

        return ResponseEntity.ok(reviewService.createReview(dto));
    }

    @GetMapping
    public List<ReviewDTO> getAllReviews() {
        return reviewService.getAllReviews();
    }

    // GET REVIEWS BY COLLEGE
    @GetMapping("/college/{collegeId}")
    public List<ReviewDTO> getReviewsByCollege(@PathVariable Long collegeId) {
        return reviewService.getReviewsByCollege(collegeId);
    }
    @GetMapping("/search")
    public List<ReviewDTO> searchReviews(
            @RequestParam(required = false) Long collegeId,
            @RequestParam(required = false) String userName,
            @RequestParam(required = false) Double rating,
            @RequestParam(required = false) LocalDateTime fromDate) {

        return reviewService.searchReviews(
                collegeId,
                (userName != null && userName.isEmpty()) ? null : userName,
                rating,
                fromDate
        );
    }
    
    
 // ✅ UPDATE REVIEW
    @PutMapping("/{id}")
    public ResponseEntity<ReviewDTO> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewDTO dto) {

        return ResponseEntity.ok(reviewService.updateReview(id, dto));
    }
    // DELETE REVIEW
    @DeleteMapping("/{reviewId}")
    public void deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
    }
}