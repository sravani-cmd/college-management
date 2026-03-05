package com.ramanasoft.college.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CoursePanelDTO {

    @NotBlank
    private String courseName;

    @NotNull
    private Double fees;

    @NotBlank
    private String eligibility;

    @NotNull
    private Long collegeId;   // DB primary key of CollegePanel
}
