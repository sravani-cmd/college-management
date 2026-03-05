package com.ramanasoft.college.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FacultyDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String title;

    @NotBlank
    private String qualification;

    @NotBlank
    private String researchArea;

    @NotNull
    private Long collegeId;
}
