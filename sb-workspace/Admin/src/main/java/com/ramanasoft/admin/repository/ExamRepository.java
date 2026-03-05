package com.ramanasoft.admin.repository;

import com.ramanasoft.admin.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

    // Existing
    List<Exam> findByLevel(String level);
    List<Exam> findByExamDateAfter(LocalDate date);
    Exam findByName(String name);

    // 🔍 DYNAMIC SEARCH
    @Query("SELECT e FROM Exam e WHERE " +
           "(:name IS NULL OR LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
           "(:level IS NULL OR e.level = :level) AND " +
           "(:examDate IS NULL OR e.examDate >= :examDate)")
    List<Exam> searchExams(
            @Param("name") String name,
            @Param("level") String level,
            @Param("examDate") LocalDate examDate
    );
}
