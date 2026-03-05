package com.ramanasoft.college.repository;


import com.ramanasoft.college.entity.GalleryPanel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GalleryPanelRepository extends JpaRepository<GalleryPanel, Long> {

    // ✅ CORRECT METHOD
    List<GalleryPanel> findByCollegePanelCollegeId(Long collegeId);
}
