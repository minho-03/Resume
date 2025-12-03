package com.example.resume.controller;

import com.example.resume.dto.ApiResponse;
import com.example.resume.dto.SkillDTO;
import com.example.resume.service.SkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;

    // 기술스택 추가
    @PostMapping
    public ResponseEntity<ApiResponse<SkillDTO>> addSkill(
            @PathVariable Long resumeId,
            @Valid @RequestBody SkillDTO dto) {
        try {
            SkillDTO skill = skillService.addSkill(resumeId, dto);
            return ResponseEntity.ok(ApiResponse.success("기술스택이 추가되었습니다.", skill));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 기술스택 목록 조회
    @GetMapping
    public ResponseEntity<ApiResponse<List<SkillDTO>>> getSkills(
            @PathVariable Long resumeId) {
        try {
            List<SkillDTO> skills = skillService.getSkillsByResumeId(resumeId);
            return ResponseEntity.ok(ApiResponse.success(skills));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 기술스택 수정
    @PutMapping("/{skillId}")
    public ResponseEntity<ApiResponse<SkillDTO>> updateSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId,
            @Valid @RequestBody SkillDTO dto) {
        try {
            SkillDTO skill = skillService.updateSkill(skillId, dto);
            return ResponseEntity.ok(ApiResponse.success("기술스택이 수정되었습니다.", skill));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 기술스택 삭제
    @DeleteMapping("/{skillId}")
    public ResponseEntity<ApiResponse<Void>> deleteSkill(
            @PathVariable Long resumeId,
            @PathVariable Long skillId) {
        try {
            skillService.deleteSkill(skillId);
            return ResponseEntity.ok(ApiResponse.success("기술스택이 삭제되었습니다.", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}