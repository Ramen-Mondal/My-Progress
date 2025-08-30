package com.example.Practice30_8_25.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AddStudentDto {
    @NotBlank
    private String name;
    @NotBlank
    private String email;
    @NotBlank
    private LocalDate birthDate;
}
