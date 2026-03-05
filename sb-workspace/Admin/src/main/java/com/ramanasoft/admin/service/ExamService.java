package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.ExamDTO;
import java.time.LocalDate;
import java.util.List;

public interface ExamService {

    ExamDTO createExam(ExamDTO dto);

    List<ExamDTO> getAllExams();

    ExamDTO getExamById(Long id);

    ExamDTO updateExam(Long id, ExamDTO dto);

    void deleteExam(Long id);

    // 🔍 SEARCH
    List<ExamDTO> searchExams(String name, String level, LocalDate examDate);
}
