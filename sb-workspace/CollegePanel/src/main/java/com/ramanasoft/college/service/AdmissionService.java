package com.ramanasoft.college.service;

import com.ramanasoft.college.dto.AdmissionDTO;
import com.ramanasoft.college.entity.Admission;
import java.util.List;

public interface AdmissionService {

    Admission applyAdmission(AdmissionDTO dto);

    Admission getByAdmissionId(Long admissionId);

    List<Admission> getAllAdmissions();

    List<Admission> getByCollegeId(String collegeCode);

    Admission updateAdmission(Long admissionId, AdmissionDTO dto);

    void deleteAdmission(Long admissionId);
}