package com.example.resume.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillDTO {
    private Long skillId;

    @NotBlank(message = "기술명은 필수입니다.")
    private String skillName;

    private String skillType;
    private String proficiency;
}