package com.example.resume.service;

import com.example.resume.dto.EducationDTO;
import com.example.resume.entity.Education;
import com.example.resume.entity.Resume;
import com.example.resume.repository.EducationRepository;
import com.example.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EducationService {

    private final EducationRepository educationRepository;
    private final ResumeRepository resumeRepository;

    // 학력 추가
    public EducationDTO addEducation(Long resumeId, EducationDTO dto) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        Education education = Education.builder()
                .resume(resume)
                .schoolName(dto.getSchoolName())
                .major(dto.getMajor())
                .degree(dto.getDegree())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .status(dto.getStatus())
                .build();

        Education saved = educationRepository.save(education);
        return convertToDTO(saved);
    }

    // 학력 목록 조회
    @Transactional(readOnly = true)
    public List<EducationDTO> getEducationsByResumeId(Long resumeId) {
        List<Education> educations = educationRepository.findByResume_ResumeId(resumeId);
        return educations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 학력 수정
    public EducationDTO updateEducation(Long educationId, EducationDTO dto) {
        Education education = educationRepository.findById(educationId)
                .orElseThrow(() -> new RuntimeException("학력 정보를 찾을 수 없습니다."));

        education.setSchoolName(dto.getSchoolName());
        education.setMajor(dto.getMajor());
        education.setDegree(dto.getDegree());
        education.setStartDate(dto.getStartDate());
        education.setEndDate(dto.getEndDate());
        education.setStatus(dto.getStatus());

        return convertToDTO(education);
    }

    // 학력 삭제
    public void deleteEducation(Long educationId) {
        if (!educationRepository.existsById(educationId)) {
            throw new RuntimeException("학력 정보를 찾을 수 없습니다.");
        }
        educationRepository.deleteById(educationId);
    }

    private EducationDTO convertToDTO(Education education) {
        return EducationDTO.builder()
                .educationId(education.getEducationId())
                .schoolName(education.getSchoolName())
                .major(education.getMajor())
                .degree(education.getDegree())
                .startDate(education.getStartDate())
                .endDate(education.getEndDate())
                .status(education.getStatus())
                .build();
    }
}