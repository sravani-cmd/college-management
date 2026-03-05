package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.FacultyPanel;
import java.util.List;

public interface FacultyPanelService {

    FacultyPanel createFaculty(Long collegeId, FacultyPanel faculty);

    FacultyPanel getFacultyById(Long facultyId);

    List<FacultyPanel> getFacultiesByCollegeId(Long collegeId);

    List<FacultyPanel> getAllFaculties();

    FacultyPanel updateFaculty(Long facultyId, FacultyPanel faculty);

    void deleteFaculty(Long facultyId);
}
