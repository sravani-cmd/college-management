package com.ramanasoft.college.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ramanasoft.college.dto.CollegePanelDTO;
import com.ramanasoft.college.dto.LoginRequestDTO;
import com.ramanasoft.college.service.CollegePanelService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/colleges")
public class CollegePanelController {

    @Autowired
    private CollegePanelService collegePanelService;

    // -------- CREATE --------
    @PostMapping
    public ResponseEntity<CollegePanelDTO> createCollege(@Valid @RequestBody CollegePanelDTO dto) {
        CollegePanelDTO createdCollege = collegePanelService.createCollege(dto);
        return ResponseEntity.ok(createdCollege);
    }

    // -------- UPDATE BY COLLEGE CODE --------
    @PutMapping("/{collegeCode}")
    public ResponseEntity<CollegePanelDTO> updateCollege(
            @PathVariable String collegeCode,
            @Valid @RequestBody CollegePanelDTO dto) {

        CollegePanelDTO updatedCollege = collegePanelService.updateCollege(collegeCode, dto);
        return ResponseEntity.ok(updatedCollege);
    }

    // -------- DELETE BY COLLEGE CODE --------
    @DeleteMapping("/{collegeCode}")
    public ResponseEntity<Void> deleteCollege(@PathVariable String collegeCode) {
        collegePanelService.deleteCollege(collegeCode);
        return ResponseEntity.noContent().build();
    }

    // -------- GET BY COLLEGE CODE --------
    @GetMapping("/{collegeCode}")
    public ResponseEntity<CollegePanelDTO> getCollegeByCode(@PathVariable String collegeCode) {
        CollegePanelDTO college = collegePanelService.getCollegeByCode(collegeCode);
        return ResponseEntity.ok(college);
    }

    // -------- GET ALL --------
    @GetMapping("/all")
    public ResponseEntity<List<CollegePanelDTO>> getAllColleges() {
        List<CollegePanelDTO> colleges = collegePanelService.getAllColleges();
        return ResponseEntity.ok(colleges);
    }

    // -------- LOGIN --------
    @PostMapping("/login")
    public ResponseEntity<CollegePanelDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        CollegePanelDTO college = collegePanelService.login(
                loginRequest.getCollegeCode(),
                loginRequest.getPassword()
        );
        return ResponseEntity.ok(college);
    }
}