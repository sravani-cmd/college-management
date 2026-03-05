package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.CollegePanel;
import com.ramanasoft.college.entity.FacultyPanel;
import com.ramanasoft.college.repository.CollegePanelRepository;
import com.ramanasoft.college.repository.FacultyPanelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyPanelServiceImpl implements FacultyPanelService {

    private final FacultyPanelRepository facultyRepository;
    private final CollegePanelRepository collegeRepository;

    public FacultyPanelServiceImpl(FacultyPanelRepository facultyRepository,
                                   CollegePanelRepository collegeRepository) {
        this.facultyRepository = facultyRepository;
        this.collegeRepository = collegeRepository;
    }

    @Override
    public FacultyPanel createFaculty(Long collegeId, FacultyPanel faculty) {

        CollegePanel college = collegeRepository.findById(collegeId)
                .orElseThrow(() ->
                        new RuntimeException("College not found with id: " + collegeId));

        faculty.setCollegePanel(college);
        return facultyRepository.save(faculty);
    }

    @Override
    public FacultyPanel getFacultyById(Long facultyId) {
        return facultyRepository.findById(facultyId)
                .orElseThrow(() ->
                        new RuntimeException("Faculty not found with id: " + facultyId));
    }

    @Override
    public List<FacultyPanel> getFacultiesByCollegeId(Long collegeId) {
        return facultyRepository.findByCollegePanelCollegeId(collegeId);
    }

    @Override
    public List<FacultyPanel> getAllFaculties() {
        return facultyRepository.findAll();
    }

    @Override
    public FacultyPanel updateFaculty(Long facultyId, FacultyPanel faculty) {

        FacultyPanel existing = facultyRepository.findById(facultyId)
                .orElseThrow(() ->
                        new RuntimeException("Faculty not found with id: " + facultyId));

        existing.setName(faculty.getName());
        existing.setTitle(faculty.getTitle());
        existing.setQualification(faculty.getQualification());
        existing.setResearchArea(faculty.getResearchArea());

        return facultyRepository.save(existing);
    }

    @Override
    public void deleteFaculty(Long facultyId) {
        if (!facultyRepository.existsById(facultyId)) {
            throw new RuntimeException("Faculty not found with id: " + facultyId);
        }
        facultyRepository.deleteById(facultyId);
    }
}
