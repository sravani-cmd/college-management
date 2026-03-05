package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.CourseDTO;
import java.util.List;

public interface CourseService {

    CourseDTO createCourse(CourseDTO dto);

    List<CourseDTO> getAllCourses();

    CourseDTO getCourseById(Long id);

    List<CourseDTO> getCoursesByCollege(Long collegeId);

    List<CourseDTO> getCoursesByCategory(Long categoryId);

    CourseDTO updateCourse(Long id, CourseDTO dto);

    void deleteCourse(Long id);

    // 🔍 SEARCH
    List<CourseDTO> searchCourses(
            String name,
            Long collegeId,
            Long categoryId,
            Double fees,
            String duration
    );
}
