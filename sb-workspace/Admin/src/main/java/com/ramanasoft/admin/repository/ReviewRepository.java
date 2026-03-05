package com.ramanasoft.admin.repository;

import com.ramanasoft.admin.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByCollegeId(Long collegeId);

    // 🔍 DYNAMIC SEARCH
    @Query("""
        SELECT r FROM Review r WHERE
        (:collegeId IS NULL OR r.college.id = :collegeId) AND
        (:userName IS NULL OR LOWER(r.userName) LIKE LOWER(CONCAT('%', :userName, '%'))) AND
        (:rating IS NULL OR r.rating >= :rating) AND
        (:fromDate IS NULL OR r.createdAt >= :fromDate)
    """)
    List<Review> searchReviews(
            @Param("collegeId") Long collegeId,
            @Param("userName") String userName,
            @Param("rating") Double rating,
            @Param("fromDate") LocalDateTime fromDate
    );
}
