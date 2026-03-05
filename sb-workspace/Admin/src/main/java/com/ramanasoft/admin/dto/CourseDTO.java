package com.ramanasoft.admin.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CourseDTO {

    private Long id;

    @NotBlank(message = "Course name is required")
    @Size(min = 2, max = 100)
    private String name;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotNull(message = "Fees is required")
    @Positive(message = "Fees must be positive")
    private Double fees;

    @NotBlank(message = "Eligibility is required")
    private String eligibility;

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    @NotNull(message = "College ID is required")
    private Long collegeId;
}
