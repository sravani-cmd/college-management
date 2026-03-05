package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.ExamDTO;
import com.ramanasoft.admin.entity.Exam;
import com.ramanasoft.admin.repository.ExamRepository;
import com.ramanasoft.admin.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public ExamDTO createExam(ExamDTO dto) {
        Exam exam = modelMapper.map(dto, Exam.class);
        return modelMapper.map(repository.save(exam), ExamDTO.class);
    }

    @Override
    public List<ExamDTO> getAllExams() {
        return repository.findAll()
                .stream()
                .map(exam -> modelMapper.map(exam, ExamDTO.class))
                .collect(Collectors.toList());
    }
    @Override
    public ExamDTO getExamById(Long id) {
        Exam exam = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        return modelMapper.map(exam, ExamDTO.class);
    }

    @Override
    public ExamDTO updateExam(Long id, ExamDTO dto) {
        Exam exam = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        exam.setName(dto.getName());
        exam.setDescription(dto.getDescription());
        exam.setExamDate(dto.getExamDate());
        exam.setLevel(dto.getLevel());

        return modelMapper.map(repository.save(exam), ExamDTO.class);
    }

    @Override
    public void deleteExam(Long id) {
        repository.deleteById(id);
    }
    @Override
    public List<ExamDTO> searchExams(String name, String level, LocalDate examDate) {

        return repository.searchExams(
                        name,
                        level,
                        examDate
                )
                .stream()
                .map(exam -> modelMapper.map(exam, ExamDTO.class))
                .toList();
    }

}
