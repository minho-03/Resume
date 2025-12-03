package com.example.resume.repository;

import com.example.resume.entity.BasicInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BasicInfoRepository extends JpaRepository<BasicInfo, Long> {
    Optional<BasicInfo> findByResume_ResumeId(Long resumeId);
}