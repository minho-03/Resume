package com.example.resume.repository;

import com.example.resume.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {
    List<Resume> findByUser_UserId(Long userId);
    List<Resume> findByIsPublicTrue();
}