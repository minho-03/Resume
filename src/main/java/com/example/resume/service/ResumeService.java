package com.example.resume.service;

import com.example.resume.dto.*;
import com.example.resume.entity.*;
import com.example.resume.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;
    private final BasicInfoRepository basicInfoRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final SkillRepository skillRepository;

    // 이력서 생성
    public ResumeDTO createResume(Long userId, ResumeCreateDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("사용자를 찾을 수 없습니다."));

        Resume resume = Resume.builder()
                .user(user)
                .title(dto.getTitle())
                .templateType(dto.getTemplateType() != null ? dto.getTemplateType() : "MODERN")
                .isPublic(dto.getIsPublic() != null ? dto.getIsPublic() : false)
                .build();

        Resume savedResume = resumeRepository.save(resume);

        return convertToDTO(savedResume);
    }

    // 이력서 목록 조회 (사용자별)
    @Transactional(readOnly = true)
    public List<ResumeDTO> getResumesByUserId(Long userId) {
        List<Resume> resumes = resumeRepository.findByUser_UserId(userId);
        return resumes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 이력서 상세 조회
    @Transactional(readOnly = true)
    public ResumeDTO getResumeById(Long resumeId) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        return convertToDetailDTO(resume);
    }

    // 이력서 수정
    public ResumeDTO updateResume(Long resumeId, ResumeCreateDTO dto) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        resume.setTitle(dto.getTitle());
        if (dto.getTemplateType() != null) {
            resume.setTemplateType(dto.getTemplateType());
        }
        if (dto.getIsPublic() != null) {
            resume.setIsPublic(dto.getIsPublic());
        }

        return convertToDTO(resume);
    }

    // 이력서 삭제
    public void deleteResume(Long resumeId) {
        if (!resumeRepository.existsById(resumeId)) {
            throw new RuntimeException("이력서를 찾을 수 없습니다.");
        }
        resumeRepository.deleteById(resumeId);
    }

    // 기본 정보 저장/수정
    public BasicInfoDTO saveBasicInfo(Long resumeId, BasicInfoDTO dto) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        BasicInfo basicInfo = basicInfoRepository.findByResume_ResumeId(resumeId)
                .orElse(BasicInfo.builder().resume(resume).build());

        basicInfo.setPhone(dto.getPhone());
        basicInfo.setAddress(dto.getAddress());
        basicInfo.setProfileImage(dto.getProfileImage());
        basicInfo.setIntroduction(dto.getIntroduction());

        BasicInfo saved = basicInfoRepository.save(basicInfo);

        return convertToBasicInfoDTO(saved);
    }

    // Entity -> DTO 변환 (기본)
    private ResumeDTO convertToDTO(Resume resume) {
        return ResumeDTO.builder()
                .resumeId(resume.getResumeId())
                .userId(resume.getUser().getUserId())
                .title(resume.getTitle())
                .templateType(resume.getTemplateType())
                .isPublic(resume.getIsPublic())
                .createdAt(resume.getCreatedAt())
                .updatedAt(resume.getUpdatedAt())
                .build();
    }

    // Entity -> DTO 변환 (상세)
    private ResumeDTO convertToDetailDTO(Resume resume) {
        ResumeDTO dto = convertToDTO(resume);

        // 기본정보
        if (resume.getBasicInfo() != null) {
            dto.setBasicInfo(convertToBasicInfoDTO(resume.getBasicInfo()));
        }

        // 학력
        dto.setEducations(resume.getEducations().stream()
                .map(this::convertToEducationDTO)
                .collect(Collectors.toList()));

        // 경력
        dto.setExperiences(resume.getExperiences().stream()
                .map(this::convertToExperienceDTO)
                .collect(Collectors.toList()));

        // 기술스택
        dto.setSkills(resume.getSkills().stream()
                .map(this::convertToSkillDTO)
                .collect(Collectors.toList()));

        return dto;
    }

    private BasicInfoDTO convertToBasicInfoDTO(BasicInfo basicInfo) {
        return BasicInfoDTO.builder()
                .infoId(basicInfo.getInfoId())
                .phone(basicInfo.getPhone())
                .address(basicInfo.getAddress())
                .profileImage(basicInfo.getProfileImage())
                .introduction(basicInfo.getIntroduction())
                .build();
    }

    private EducationDTO convertToEducationDTO(Education education) {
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

    private ExperienceDTO convertToExperienceDTO(Experience experience) {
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

    private SkillDTO convertToSkillDTO(Skill skill) {
        return SkillDTO.builder()
                .skillId(skill.getSkillId())
                .skillName(skill.getSkillName())
                .skillType(skill.getSkillType())
                .proficiency(skill.getProficiency())
                .build();
    }
}