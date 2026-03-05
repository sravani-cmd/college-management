package com.ramanasoft.college.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GalleryDTO {

    private Long id;

    @NotBlank(message = "Media type is required")
    private String mediaType;   // IMAGE / VIDEO

    @NotBlank(message = "Media URL is required")
    private String mediaUrl;

    // We expose only collegeId in DTO (BEST PRACTICE)
    private Long collegeId;
}
