package com.example.resume.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeCreateDTO {

    @NotBlank(message = "이력서 제목은 필수입니다.")
    private String title;

    private String templateType;
    private Boolean isPublic;
}