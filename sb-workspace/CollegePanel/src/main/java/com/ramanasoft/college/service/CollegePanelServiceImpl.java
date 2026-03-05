package com.ramanasoft.college.service;

import com.ramanasoft.college.dto.CollegePanelDTO;
import com.ramanasoft.college.entity.CollegePanel;
import com.ramanasoft.college.repository.CollegePanelRepository;
import com.ramanasoft.college.utility.TransactionIdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CollegePanelServiceImpl implements CollegePanelService {

    @Autowired
    private CollegePanelRepository repository;

    @Override
    public CollegePanelDTO createCollege(CollegePanelDTO dto) {
        if (dto.getCollegeCode() != null && repository.existsByCollegeCode(dto.getCollegeCode())) {
            throw new RuntimeException("College Code already exists");
        }

        CollegePanel entity = mapToEntity(dto);

        // Generate collegeCode using UUID if not provided
        if (entity.getCollegeCode() == null || entity.getCollegeCode().isEmpty()) {
            entity.setCollegeCode("COL" + TransactionIdGenerator.generate());
        }

        return mapToDto(repository.save(entity));
    }

    @Override
    public CollegePanelDTO getCollegeByCode(String collegeCode) {
        CollegePanel college = repository.findByCollegeCode(collegeCode)
                .orElseThrow(() -> new RuntimeException("College not found"));
        return mapToDto(college);
    }

    @Override
    public List<CollegePanelDTO> getAllColleges() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CollegePanelDTO updateCollege(String collegeCode, CollegePanelDTO dto) {
        CollegePanel existing = repository.findByCollegeCode(collegeCode)
                .orElseThrow(() -> new RuntimeException("College not found"));

        existing.setCollegeName(dto.getCollegeName());
        existing.setHistory(dto.getHistory());
        

        return mapToDto(repository.save(existing));
    }

    @Override
    public void deleteCollege(String collegeCode) {
        if (!repository.existsByCollegeCode(collegeCode)) {
            throw new RuntimeException("College not found");
        }
        repository.deleteByCollegeCode(collegeCode);
    }

    @Override
    public CollegePanelDTO login(String collegeCode, String password) {
        CollegePanel college = repository.findByCollegeCodeAndPassword(collegeCode, password)
                .orElseThrow(() -> new RuntimeException("Invalid Credentials"));
        return mapToDto(college);
    }

    // ---- Helper Methods ----
    private CollegePanel mapToEntity(CollegePanelDTO dto) {
        CollegePanel college = new CollegePanel();
        college.setId(dto.getId());
        college.setCollegeCode(dto.getCollegeCode());
        college.setCollegeName(dto.getCollegeName());
        college.setHistory(dto.getHistory());
        
        return college;
    }

    private CollegePanelDTO mapToDto(CollegePanel college) {
        CollegePanelDTO dto = new CollegePanelDTO();
        dto.setId(college.getId());
        dto.setCollegeCode(college.getCollegeCode());
        dto.setCollegeName(college.getCollegeName());
        dto.setHistory(college.getHistory());
        return dto;
    }
}