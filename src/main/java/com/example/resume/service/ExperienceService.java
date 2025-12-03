package com.example.resume.service;

import com.example.resume.dto.ExperienceDTO;
import com.example.resume.entity.Experience;
import com.example.resume.entity.Resume;
import com.example.resume.repository.ExperienceRepository;
import com.example.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final ResumeRepository resumeRepository;

    // 경력 추가
    public ExperienceDTO addExperience(Long resumeId, ExperienceDTO dto) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        Experience experience = Experience.builder()
                .resume(resume)
                .companyName(dto.getCompanyName())
                .position(dto.getPosition())
                .department(dto.getDepartment())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .description(dto.getDescription())
                .build();

        Experience saved = experienceRepository.save(experience);
        return convertToDTO(saved);
    }

    // 경력 목록 조회
    @Transactional(readOnly = true)
    public List<ExperienceDTO> getExperiencesByResumeId(Long resumeId) {
        List<Experience> experiences = experienceRepository.findByResume_ResumeId(resumeId);
        return experiences.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 경력 수정
    public ExperienceDTO updateExperience(Long experienceId, ExperienceDTO dto) {
        Experience experience = experienceRepository.findById(experienceId)
                .orElseThrow(() -> new RuntimeException("경력 정보를 찾을 수 없습니다."));

        experience.setCompanyName(dto.getCompanyName());
        experience.setPosition(dto.getPosition());
        experience.setDepartment(dto.getDepartment());
        experience.setStartDate(dto.getStartDate());
        experience.setEndDate(dto.getEndDate());
        experience.setDescription(dto.getDescription());

        return convertToDTO(experience);
    }

    // 경력 삭제
    public void deleteExperience(Long experienceId) {
        if (!experienceRepository.existsById(experienceId)) {
            throw new RuntimeException("경력 정보를 찾을 수 없습니다.");
        }
        experienceRepository.deleteById(experienceId);
    }

    private ExperienceDTO convertToDTO(Experience experience) {
        return ExperienceDTO.builder()
                .experienceId(experience.getExperienceId())
                .companyName(experience.getCompanyName())
                .position(experience.getPosition())
                .department(experience.getDepartment())
                .startDate(experience.getStartDate())
                .endDate(experience.getEndDate())
                .description(experience.getDescription())
                .build();
    }
}