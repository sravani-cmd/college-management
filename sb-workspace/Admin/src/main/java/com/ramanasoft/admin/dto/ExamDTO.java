package com.ramanasoft.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ExamDTO {

    private Long id;

    @NotBlank(message = "Exam name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Exam date is required")
    private LocalDate examDate;

    @NotBlank(message = "Level is required")
    private String level;
}
