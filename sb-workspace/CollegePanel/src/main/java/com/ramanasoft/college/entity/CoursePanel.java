package com.ramanasoft.college.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "course_panel")
@Data
public class CoursePanel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String courseName;

    @NotNull
    private Double fees;

    @NotBlank
    private String eligibility;

    @ManyToOne
   
    private CollegePanel collegePanel;
}
