package com.ramanasoft.admin.controller;



import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ramanasoft.admin.dto.CourseDTO;
import com.ramanasoft.admin.service.CourseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class AdminCourseController {

    private final CourseService courseService;

    @PostMapping
    public CourseDTO createCourse(
            @Valid @RequestBody CourseDTO dto) {
        return courseService.createCourse(dto);
    }
    

    @GetMapping("/search")
    public List<CourseDTO> searchCourses(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long collegeId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Double fees,
            @RequestParam(required = false) String duration) {

        return courseService.searchCourses(
                (name != null && name.isEmpty()) ? null : name,
                collegeId,
                categoryId,
                fees,
                (duration != null && duration.isEmpty()) ? null : duration
        );
    }

    @GetMapping("/{id}")
    public CourseDTO getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @GetMapping("/college/{collegeId}")
    public List<CourseDTO> getCoursesByCollege(@PathVariable Long collegeId) {
        return courseService.getCoursesByCollege(collegeId);
    }

    @GetMapping("/category/{categoryId}")
    public List<CourseDTO> getCoursesByCategory(@PathVariable Long categoryId) {
        return courseService.getCoursesByCategory(categoryId);
    }

    @PutMapping("/{id}")
    public CourseDTO updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseDTO dto) {
        return courseService.updateCourse(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "Course deleted successfully";
    }
}
