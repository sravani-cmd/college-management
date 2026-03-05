package com.ramanasoft.college.controller;

import com.ramanasoft.college.entity.CoursePanel;
import com.ramanasoft.college.service.CoursePanelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CoursePanelController {

    private final CoursePanelService service;

    public CoursePanelController(CoursePanelService service) {
        this.service = service;
    }

    // ---------------- CREATE COURSE ----------------
    // POST /api/courses/college/{collegeId}
    @PostMapping("/college/{collegeId}")
    public ResponseEntity<CoursePanel> createCourse(
            @PathVariable Long collegeId,
            @Valid @RequestBody CoursePanel course) {

        CoursePanel savedCourse = service.createCourse(collegeId, course);
        return new ResponseEntity<>(savedCourse, HttpStatus.CREATED);
    }

    // ---------------- GET COURSE BY ID ----------------
    // GET /api/courses/{courseId}
    @GetMapping("/{courseId}")
    public ResponseEntity<CoursePanel> getCourseById(@PathVariable Long courseId) {
        return ResponseEntity.ok(service.getCourseById(courseId));
    }

    // ---------------- GET COURSES BY COLLEGE ----------------
    // GET /api/courses/college/{collegeId}
    @GetMapping("/college/{collegeId}")
    public ResponseEntity<List<CoursePanel>> getCoursesByCollegeId(
            @PathVariable Long collegeId) {

        return ResponseEntity.ok(service.getCoursesByCollegeId(collegeId));
    }

    // ---------------- GET ALL COURSES ----------------
    // GET /api/courses
    @GetMapping
    public ResponseEntity<List<CoursePanel>> getAllCourses() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    // ---------------- UPDATE COURSE ----------------
    // PUT /api/courses/{courseId}
    @PutMapping("/{courseId}")
    public ResponseEntity<CoursePanel> updateCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody CoursePanel course) {

        return ResponseEntity.ok(service.updateCourse(courseId, course));
    }

    // ---------------- DELETE COURSE ----------------
    // DELETE /api/courses/{courseId}
    @DeleteMapping("/{courseId}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long courseId) {
        service.deleteCourse(courseId);
        return ResponseEntity.ok("Course deleted successfully");
    }
}
