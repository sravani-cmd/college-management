package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.CollegePanel;
import com.ramanasoft.college.entity.GalleryPanel;
import com.ramanasoft.college.repository.CollegePanelRepository;
import com.ramanasoft.college.repository.GalleryPanelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GalleryPanelServiceImpl implements GalleryPanelService {

    @Autowired
    private GalleryPanelRepository galleryRepository;

    @Autowired
    private CollegePanelRepository collegeRepository;

    @Override
    public GalleryPanel createGallery(Long collegeId, GalleryPanel galleryPanel) {

        CollegePanel collegePanel = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));

        galleryPanel.setCollegePanel(collegePanel);
        return galleryRepository.save(galleryPanel);
    }

    @Override
    public List<GalleryPanel> getGalleryByCollege(Long collegeId) {
        return galleryRepository.findByCollegePanelCollegeId(collegeId);
    }

    @Override
    public void deleteGallery(Long galleryId) {
        if (!galleryRepository.existsById(galleryId)) {
            throw new RuntimeException("Gallery not found");
        }
        galleryRepository.deleteById(galleryId);
    }
}
