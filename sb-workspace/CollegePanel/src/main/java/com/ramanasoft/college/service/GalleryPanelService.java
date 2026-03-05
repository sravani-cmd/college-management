package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.GalleryPanel;

import java.util.List;

public interface GalleryPanelService {

    GalleryPanel createGallery(Long collegeId, GalleryPanel galleryPanel);

    List<GalleryPanel> getGalleryByCollege(Long collegeId);

    void deleteGallery(Long galleryId);
}
