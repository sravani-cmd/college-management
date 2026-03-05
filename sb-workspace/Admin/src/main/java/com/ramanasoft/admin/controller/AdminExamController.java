package com.ramanasoft.admin.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ramanasoft.admin.dto.ExamDTO;
import com.ramanasoft.admin.service.ExamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/exams")
@RequiredArgsConstructor
public class AdminExamController {

    private final ExamService examService;

    @PostMapping
    public ExamDTO createExam(@Valid @RequestBody ExamDTO dto) {
        return examService.createExam(dto);
    }
    @GetMapping
    public List<ExamDTO> getAllExams() {
        return examService.getAllExams();
    }
 // 3. GET EXAM BY ID
    @GetMapping("/{id}")
    public ExamDTO getExamById(@PathVariable Long id) {
        return examService.getExamById(id);
    }
    @GetMapping("/search")
    public List<ExamDTO> searchExams(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String level,
            @RequestParam(required = false) LocalDate examDate) {

        return examService.searchExams(
                (name != null && name.isEmpty()) ? null : name,
                (level != null && level.isEmpty()) ? null : level,
                examDate
        );
    }

    // 4. UPDATE EXAM
    @PutMapping("/{id}")
    public ExamDTO updateExam(
            @PathVariable Long id,
            @Valid @RequestBody ExamDTO dto) {
        return examService.updateExam(id, dto);
    }

    // 5. DELETE EXAM
    @DeleteMapping("/{id}")
    public String deleteExam(@PathVariable Long id) {
        examService.deleteExam(id);
        return "Exam deleted successfully";
    }
}
