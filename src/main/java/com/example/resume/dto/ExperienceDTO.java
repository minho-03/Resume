package com.example.resume.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperienceDTO {
    private Long experienceId;

    @NotBlank(message = "회사명은 필수입니다.")
    private String companyName;

    private String position;
    private String department;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
}