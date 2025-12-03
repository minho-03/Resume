package com.example.resume.controller;

import com.example.resume.dto.ApiResponse;
import com.example.resume.dto.EducationDTO;
import com.example.resume.service.EducationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes/{resumeId}/educations")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService educationService;

    // 학력 추가
    @PostMapping
    public ResponseEntity<ApiResponse<EducationDTO>> addEducation(
            @PathVariable Long resumeId,
            @Valid @RequestBody EducationDTO dto) {
        try {
            EducationDTO education = educationService.addEducation(resumeId, dto);
            return ResponseEntity.ok(ApiResponse.success("학력이 추가되었습니다.", education));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 학력 목록 조회
    @GetMapping
    public ResponseEntity<ApiResponse<List<EducationDTO>>> getEducations(
            @PathVariable Long resumeId) {
        try {
            List<EducationDTO> educations = educationService.getEducationsByResumeId(resumeId);
            return ResponseEntity.ok(ApiResponse.success(educations));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 학력 수정
    @PutMapping("/{educationId}")
    public ResponseEntity<ApiResponse<EducationDTO>> updateEducation(
            @PathVariable Long resumeId,
            @PathVariable Long educationId,
            @Valid @RequestBody EducationDTO dto) {
        try {
            EducationDTO education = educationService.updateEducation(educationId, dto);
            return ResponseEntity.ok(ApiResponse.success("학력이 수정되었습니다.", education));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 학력 삭제
    @DeleteMapping("/{educationId}")
    public ResponseEntity<ApiResponse<Void>> deleteEducation(
            @PathVariable Long resumeId,
            @PathVariable Long educationId) {
        try {
            educationService.deleteEducation(educationId);
            return ResponseEntity.ok(ApiResponse.success("학력이 삭제되었습니다.", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}