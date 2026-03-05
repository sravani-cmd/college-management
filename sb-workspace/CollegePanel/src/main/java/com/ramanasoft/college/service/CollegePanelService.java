package com.ramanasoft.college.service;

import com.ramanasoft.college.dto.CollegePanelDTO;
import java.util.List;

public interface CollegePanelService {

    CollegePanelDTO createCollege(CollegePanelDTO dto);

    CollegePanelDTO getCollegeByCode(String collegeCode);

    List<CollegePanelDTO> getAllColleges();

    CollegePanelDTO updateCollege(String collegeCode, CollegePanelDTO dto); // ADD THIS

    void deleteCollege(String collegeCode);

	CollegePanelDTO login(String collegeCode, String password);
}