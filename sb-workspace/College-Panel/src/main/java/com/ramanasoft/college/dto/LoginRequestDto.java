package com.ramanasoft.college.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDto {

    @NotBlank(message = "College code is required")
    private String collegeCode;

    @NotBlank(message = "Password is required")
    private String password;
}
