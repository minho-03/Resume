package com.example.resume.controller;

import com.example.resume.dto.ApiResponse;
import com.example.resume.dto.BasicInfoDTO;
import com.example.resume.dto.ResumeCreateDTO;
import com.example.resume.dto.ResumeDTO;
import com.example.resume.service.ResumeService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    // 이력서 생성
    @PostMapping
    public ResponseEntity<ApiResponse<ResumeDTO>> createResume(
            @Valid @RequestBody ResumeCreateDTO dto,
            HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(401)
                    .body(ApiResponse.error("로그인이 필요합니다."));
        }

        try {
            ResumeDTO resume = resumeService.createResume(userId, dto);
            return ResponseEntity.ok(ApiResponse.success("이력서가 생성되었습니다.", resume));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 내 이력서 목록 조회
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<ResumeDTO>>> getMyResumes(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(401)
                    .body(ApiResponse.error("로그인이 필요합니다."));
        }

        try {
            List<ResumeDTO> resumes = resumeService.getResumesByUserId(userId);
            return ResponseEntity.ok(ApiResponse.success(resumes));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 이력서 상세 조회
    @GetMapping("/{resumeId}")
    public ResponseEntity<ApiResponse<ResumeDTO>> getResume(@PathVariable Long resumeId) {
        try {
            ResumeDTO resume = resumeService.getResumeById(resumeId);
            return ResponseEntity.ok(ApiResponse.success(resume));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 이력서 수정
    @PutMapping("/{resumeId}")
    public ResponseEntity<ApiResponse<ResumeDTO>> updateResume(
            @PathVariable Long resumeId,
            @Valid @RequestBody ResumeCreateDTO dto) {
        try {
            ResumeDTO resume = resumeService.updateResume(resumeId, dto);
            return ResponseEntity.ok(ApiResponse.success("이력서가 수정되었습니다.", resume));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 이력서 삭제
    @DeleteMapping("/{resumeId}")
    public ResponseEntity<ApiResponse<Void>> deleteResume(@PathVariable Long resumeId) {
        try {
            resumeService.deleteResume(resumeId);
            return ResponseEntity.ok(ApiResponse.success("이력서가 삭제되었습니다.", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    // 기본정보 저장/수정
    @PostMapping("/{resumeId}/basic-info")
    public ResponseEntity<ApiResponse<BasicInfoDTO>> saveBasicInfo(
            @PathVariable Long resumeId,
            @RequestBody BasicInfoDTO dto) {
        try {
            BasicInfoDTO basicInfo = resumeService.saveBasicInfo(resumeId, dto);
            return ResponseEntity.ok(ApiResponse.success("기본정보가 저장되었습니다.", basicInfo));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}