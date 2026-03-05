package com.ramanasoft.college.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "faculty_panel")
@Data
public class FacultyPanel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Faculty name is required")
    private String name;

    @NotBlank(message = "Title is required")
    private String title;   // Professor / Associate Professor / Assistant Professor

    @NotBlank(message = "Qualification is required")
    private String qualification;

    @NotBlank(message = "Research area is required")
    private String researchArea;

    @ManyToOne(fetch = FetchType.LAZY)
    
    private CollegePanel collegePanel;
}
