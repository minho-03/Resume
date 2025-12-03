package com.example.resume.controller;

import com.example.resume.dto.ApiResponse;
import com.example.resume.dto.ExperienceDTO;
import com.example.resume.service.ExperienceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/experiences")
@RequiredArgsConstructor
public class ExperienceController {

    private final ExperienceService experienceService;

    // 경력 추가
    @PostMapping
    public ResponseEntity<ApiResponse<ExperienceDTO>> addExperience(
            @PathVariable Long resumeId,
            @Valid @RequestBody ExperienceDTO dto) {
        try {
            ExperienceDTO experience = experienceService.addExperience(resumeId, dto);
            return ResponseEntity.ok(ApiResponse.success("경력이 추가되었습니다.", experience));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 경력 목록 조회
    @GetMapping
    public ResponseEntity<ApiResponse<List<ExperienceDTO>>> getExperiences(
            @PathVariable Long resumeId) {
        try {
            List<ExperienceDTO> experiences = experienceService.getExperiencesByResumeId(resumeId);
            return ResponseEntity.ok(ApiResponse.success(experiences));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 경력 수정
    @PutMapping("/{experienceId}")
    public ResponseEntity<ApiResponse<ExperienceDTO>> updateExperience(
            @PathVariable Long resumeId,
            @PathVariable Long experienceId,
            @Valid @RequestBody ExperienceDTO dto) {
        try {
            ExperienceDTO experience = experienceService.updateExperience(experienceId, dto);
            return ResponseEntity.ok(ApiResponse.success("경력이 수정되었습니다.", experience));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 경력 삭제
    @DeleteMapping("/{experienceId}")
    public ResponseEntity<ApiResponse<Void>> deleteExperience(
            @PathVariable Long resumeId,
            @PathVariable Long experienceId) {
        try {
            experienceService.deleteExperience(experienceId);
            return ResponseEntity.ok(ApiResponse.success("경력이 삭제되었습니다.", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}