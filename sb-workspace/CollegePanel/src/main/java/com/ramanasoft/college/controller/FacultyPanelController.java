package com.ramanasoft.college.controller;

import com.ramanasoft.college.entity.FacultyPanel;
import com.ramanasoft.college.service.FacultyPanelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculties")
@CrossOrigin(origins = "*")
public class FacultyPanelController {

    private final FacultyPanelService service;

    public FacultyPanelController(FacultyPanelService service) {
        this.service = service;
    }

    // ✅ CREATE FACULTY
    // POST /api/faculties/college/{collegeId}
    @PostMapping("/college/{collegeId}")
    public ResponseEntity<FacultyPanel> createFaculty(
            @PathVariable Long collegeId,
            @Valid @RequestBody FacultyPanel faculty) {

        return new ResponseEntity<>(
                service.createFaculty(collegeId, faculty),
                HttpStatus.CREATED);
    }

    // ✅ GET FACULTY BY ID
    // GET /api/faculties/{facultyId}
    @GetMapping("/{facultyId}")
    public ResponseEntity<FacultyPanel> getFacultyById(
            @PathVariable Long facultyId) {

        return ResponseEntity.ok(service.getFacultyById(facultyId));
    }

    // ✅ GET FACULTIES BY COLLEGE
    // GET /api/faculties/college/{collegeId}
    @GetMapping("/college/{collegeId}")
    public ResponseEntity<List<FacultyPanel>> getFacultiesByCollegeId(
            @PathVariable Long collegeId) {

        return ResponseEntity.ok(service.getFacultiesByCollegeId(collegeId));
    }

    // ✅ GET ALL FACULTIES
    // GET /api/faculties
    @GetMapping
    public ResponseEntity<List<FacultyPanel>> getAllFaculties() {
        return ResponseEntity.ok(service.getAllFaculties());
    }

    // ✅ UPDATE FACULTY
    // PUT /api/faculties/{facultyId}
    @PutMapping("/{facultyId}")
    public ResponseEntity<FacultyPanel> updateFaculty(
            @PathVariable Long facultyId,
            @Valid @RequestBody FacultyPanel faculty) {

        return ResponseEntity.ok(
                service.updateFaculty(facultyId, faculty));
    }

    // ✅ DELETE FACULTY
    // DELETE /api/faculties/{facultyId}
    @DeleteMapping("/{facultyId}")
    public ResponseEntity<String> deleteFaculty(
            @PathVariable Long facultyId) {

        service.deleteFaculty(facultyId);
        return ResponseEntity.ok("Faculty deleted successfully");
    }
}
