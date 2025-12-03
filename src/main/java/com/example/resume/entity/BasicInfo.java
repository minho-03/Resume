package com.example.resume.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "basic_info")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BasicInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long infoId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @Column(length = 20)
    private String phone;

    @Column(length = 200)
    private String address;

    @Column(length = 500)
    private String profileImage;

    @Column(columnDefinition = "TEXT")
    private String introduction;
}