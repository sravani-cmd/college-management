package com.ramanasoft.admin.controller;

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

import com.ramanasoft.admin.dto.CollegeRequestDTO;
import com.ramanasoft.admin.dto.CollegeResponseDTO;
import com.ramanasoft.admin.service.CollegeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/colleges")
@RequiredArgsConstructor
public class AdminCollegeController {

    private final CollegeService collegeService;

    // CREATE
    @PostMapping("/add")
    public ResponseEntity<CollegeResponseDTO> saveCollege(
            @Valid @RequestBody CollegeRequestDTO dto) {

        return ResponseEntity.ok(collegeService.createCollege(dto));
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<CollegeResponseDTO> updateCollege(
            @PathVariable Long id,
            @Valid @RequestBody CollegeRequestDTO dto) {

        return ResponseEntity.ok(collegeService.updateCollege(id, dto));
    }
 // GET BY ID
    @GetMapping("/{id}")
    public CollegeResponseDTO getCollege(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }

    // GET BY ID
    @GetMapping("/search")
    public ResponseEntity<List<CollegeResponseDTO>> searchColleges(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String imageUrl,
            @RequestParam(required = false) String ranking,
            @RequestParam(required = false) String accreditation,
            @RequestParam(required = false) Double highestPackage,
            @RequestParam(required = false) Double fees,
            @RequestParam(required = false) String websiteUrl) {

        List<CollegeResponseDTO> colleges = collegeService.searchColleges(
                name, description, city, state, imageUrl, ranking, accreditation, highestPackage, fees, websiteUrl
        );

        return ResponseEntity.ok(colleges);
    }


    // GET ALL
    @GetMapping
    public ResponseEntity<List<CollegeResponseDTO>> getAll() {
        return ResponseEntity.ok(collegeService.getAllColleges());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        collegeService.deleteCollege(id);
        return ResponseEntity.noContent().build();
    }
}
