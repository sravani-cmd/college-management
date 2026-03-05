package com.ramanasoft.admin.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ramanasoft.admin.dto.CollegeRequestDTO;
import com.ramanasoft.admin.dto.CollegeResponseDTO;
import com.ramanasoft.admin.entity.College;
import com.ramanasoft.admin.repository.CollegeRepository;

@Service
public class CollegeServiceImpl implements CollegeService {
    @Autowired
    private  CollegeRepository collegeRepository;
    @Autowired
    private ModelMapper modelMapper;

    // CREATE
    @Override
    public CollegeResponseDTO createCollege(CollegeRequestDTO dto) {
        College college = modelMapper.map(dto, College.class);
        College saved = collegeRepository.save(college);
        return modelMapper.map(saved, CollegeResponseDTO.class);
    }

    // UPDATE ✅ FIXED
    @Override
    public CollegeResponseDTO updateCollege(Long id, CollegeRequestDTO dto) {

        College college = collegeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("College not found"));

        // ❌ DO NOT TOUCH ID
        mapDtoToEntity(dto, college);

        return mapEntityToDto(collegeRepository.save(college));
    }

    @Override
    public CollegeResponseDTO getCollegeById(Long id) {
        return collegeRepository.findById(id)
                .map(this::mapEntityToDto)
                .orElseThrow(() -> new RuntimeException("College not found"));
    }

    @Override
    public List<CollegeResponseDTO> getAllColleges() {
        return collegeRepository.findAll()
                .stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCollege(Long id) {
        collegeRepository.deleteById(id);
    }

    // =========================
    // MAPPING METHODS
    // =========================

    private void mapDtoToEntity(CollegeRequestDTO dto, College college) {
        college.setName(dto.getName());
        college.setDescription(dto.getDescription());
        college.setCity(dto.getCity());
        college.setState(dto.getState());
        college.setImageUrl(dto.getImageUrl());
        college.setRanking(dto.getRanking());
        college.setAccreditation(dto.getAccreditation());
        college.setHighestPackage(dto.getHighestPackage());
        college.setFees(dto.getFees());
        college.setWebsiteUrl(dto.getWebsiteUrl());
    }

    private CollegeResponseDTO mapEntityToDto(College college) {
        CollegeResponseDTO dto = new CollegeResponseDTO();
        dto.setId(college.getId());
        dto.setName(college.getName());
        dto.setCity(college.getCity());
        dto.setState(college.getState());
        
        
        return dto;
    }
    @Override
    public List<CollegeResponseDTO> searchColleges(String name, String description, String city, String state,
                                                   String imageUrl, String ranking, String accreditation,
                                                   Double highestPackage, Double fees, String websiteUrl) {
        List<College> colleges = collegeRepository.searchColleges(
                (name != null && name.isEmpty()) ? null : name,
                (description != null && description.isEmpty()) ? null : description,
                (city != null && city.isEmpty()) ? null : city,
                (state != null && state.isEmpty()) ? null : state,
                (imageUrl != null && imageUrl.isEmpty()) ? null : imageUrl,
                (ranking != null && ranking.isEmpty()) ? null : ranking,
                (accreditation != null && accreditation.isEmpty()) ? null : accreditation,
                highestPackage,
                fees,
                (websiteUrl != null && websiteUrl.isEmpty()) ? null : websiteUrl
        );

        return colleges.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }
}

