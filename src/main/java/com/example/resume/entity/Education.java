package com.example.resume.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "education")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long educationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resume_id", nullable = false)
    private Resume resume;

    @Column(nullable = false, length = 100)
    private String schoolName;

    @Column(length = 100)
    private String major;

    @Column(length = 50)
    private String degree;

    private LocalDate startDate;

    private LocalDate endDate;

    @Column(length = 20)
    private String status; // 재학중, 졸업, 휴학 등
}