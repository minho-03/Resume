package com.example.resume.controller;

import com.example.resume.dto.ResumeDTO;
import com.example.resume.service.ResumeService;
import com.example.resume.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ViewController {

    private final UserService userService;
    private final ResumeService resumeService;

    // 메인 페이지
    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            model.addAttribute("userName", session.getAttribute("userName"));
        }
        return "index";
    }

    // 로그인 페이지
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 로그아웃
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    // 회원가입 페이지
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // 이력서 목록 페이지
    @GetMapping("/resumes")
    public String resumeList(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            List<ResumeDTO> resumes = resumeService.getResumesByUserId(userId);
            model.addAttribute("resumes", resumes);
            model.addAttribute("userName", session.getAttribute("userName"));
            return "resume-list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "resume-list";
        }
    }

    // 이력서 작성 페이지
    @GetMapping("/resumes/create")
    public String createResume(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        return "resume-create";
    }

    // 이력서 상세/수정 페이지
    @GetMapping("/resumes/{resumeId}")
    public String resumeDetail(@PathVariable Long resumeId, HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            ResumeDTO resume = resumeService.getResumeById(resumeId);
            model.addAttribute("resume", resume);
            model.addAttribute("userName", session.getAttribute("userName"));
            return "resume-detail";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/resumes";
        }
    }
    // 이력서 미리보기 페이지
    @GetMapping("/resumes/{resumeId}/preview")
    public String resumePreview(@PathVariable Long resumeId, HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            ResumeDTO resume = resumeService.getResumeById(resumeId);
            model.addAttribute("resume", resume);
            return "resume-preview";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/resumes";
        }
    }
}