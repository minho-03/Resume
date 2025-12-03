package com.example.resume.service;

import com.example.resume.dto.SkillDTO;
import com.example.resume.entity.Skill;
import com.example.resume.entity.Resume;
import com.example.resume.repository.SkillRepository;
import com.example.resume.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SkillService {

    private final SkillRepository skillRepository;
    private final ResumeRepository resumeRepository;

    // 기술스택 추가
    public SkillDTO addSkill(Long resumeId, SkillDTO dto) {
        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("이력서를 찾을 수 없습니다."));

        Skill skill = Skill.builder()
                .resume(resume)
                .skillName(dto.getSkillName())
                .skillType(dto.getSkillType())
                .proficiency(dto.getProficiency())
                .build();

        Skill saved = skillRepository.save(skill);
        return convertToDTO(saved);
    }

    // 기술스택 목록 조회
    @Transactional(readOnly = true)
    public List<SkillDTO> getSkillsByResumeId(Long resumeId) {
        List<Skill> skills = skillRepository.findByResume_ResumeId(resumeId);
        return skills.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // 기술스택 수정
    public SkillDTO updateSkill(Long skillId, SkillDTO dto) {
        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("기술스택 정보를 찾을 수 없습니다."));

        skill.setSkillName(dto.getSkillName());
        skill.setSkillType(dto.getSkillType());
        skill.setProficiency(dto.getProficiency());

        return convertToDTO(skill);
    }

    // 기술스택 삭제
    public void deleteSkill(Long skillId) {
        if (!skillRepository.existsById(skillId)) {
            throw new RuntimeException("기술스택 정보를 찾을 수 없습니다.");
        }
        skillRepository.deleteById(skillId);
    }

    private SkillDTO convertToDTO(Skill skill) {
        return SkillDTO.builder()
                .skillId(skill.getSkillId())
                .skillName(skill.getSkillName())
                .skillType(skill.getSkillType())
                .proficiency(skill.getProficiency())
                .build();
    }
}