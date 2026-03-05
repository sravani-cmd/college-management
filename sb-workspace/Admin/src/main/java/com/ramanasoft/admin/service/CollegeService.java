package com.ramanasoft.admin.service;

import java.util.List;

import com.ramanasoft.admin.dto.CollegeRequestDTO;
import com.ramanasoft.admin.dto.CollegeResponseDTO;

public interface CollegeService {
    CollegeResponseDTO createCollege(CollegeRequestDTO dto);
    CollegeResponseDTO updateCollege(Long id, CollegeRequestDTO dto);
    CollegeResponseDTO getCollegeById(Long id);
    List<CollegeResponseDTO> getAllColleges();
    void deleteCollege(Long id);

    List<CollegeResponseDTO> searchColleges(String name, String description, String city, String state,
            String imageUrl, String ranking, String accreditation,
            Double highestPackage, Double fees, String websiteUrl);
}
