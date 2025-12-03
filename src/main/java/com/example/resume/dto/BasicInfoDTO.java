package com.example.resume.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BasicInfoDTO {
    private Long infoId;
    private String phone;
    private String address;
    private String profileImage;
    private String introduction;
}