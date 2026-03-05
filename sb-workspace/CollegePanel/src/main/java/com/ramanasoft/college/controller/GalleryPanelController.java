package com.ramanasoft.college.controller;

import com.ramanasoft.college.entity.GalleryPanel;
import com.ramanasoft.college.service.GalleryPanelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/galleries")
@CrossOrigin(origins = "*")
public class GalleryPanelController {

    @Autowired
    private GalleryPanelService galleryService;

    // CREATE Gallery
    @PostMapping("/college/{collegeId}")
    public ResponseEntity<GalleryPanel> createGallery(
            @PathVariable Long collegeId,
            @Valid @RequestBody GalleryPanel galleryPanel) {

        return ResponseEntity.ok(
                galleryService.createGallery(collegeId, galleryPanel)
        );
    }

    // GET Gallery by College
    @GetMapping("/college/{collegeId}")
    public ResponseEntity<List<GalleryPanel>> getGalleryByCollege(
            @PathVariable Long collegeId) {

        return ResponseEntity.ok(
                galleryService.getGalleryByCollege(collegeId)
        );
    }

    // DELETE Gallery
    @DeleteMapping("/{galleryId}")
    public ResponseEntity<String> deleteGallery(@PathVariable Long galleryId) {

        galleryService.deleteGallery(galleryId);
        return ResponseEntity.ok("Gallery deleted successfully");
    }
}
