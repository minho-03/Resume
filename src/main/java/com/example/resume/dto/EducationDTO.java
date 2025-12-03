package com.example.resume.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationDTO {
    private Long educationId;

    @NotBlank(message = "학교명은 필수입니다.")
    private String schoolName;

    private String major;
    private String degree;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
}