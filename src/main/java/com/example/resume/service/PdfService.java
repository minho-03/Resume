package com.example.resume.service;

import com.example.resume.dto.ResumeDTO;
import com.lowagie.text.DocumentException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class PdfService {

    private final ResumeService resumeService;

    public byte[] generateResumePdf(Long resumeId) throws IOException, DocumentException {
        // 이력서 데이터 가져오기
        ResumeDTO resume = resumeService.getResumeById(resumeId);

        // HTML 생성
        String html = generateResumeHtml(resume);

        // PDF 생성
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ITextRenderer renderer = new ITextRenderer();
        renderer.setDocumentFromString(html);
        renderer.layout();
        renderer.createPDF(outputStream);

        return outputStream.toByteArray();
    }

    private String generateResumeHtml(ResumeDTO resume) {
        StringBuilder html = new StringBuilder();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy.MM");

        html.append("<!DOCTYPE html>");
        html.append("<html><head><meta charset='UTF-8'/>");
        html.append("<style>");
        html.append(getCssStyles(resume.getTemplateType()));
        html.append("</style></head><body>");

        html.append("<div class='resume-container'>");

        // 헤더 (이름 및 제목)
        html.append("<div class='header'>");
        html.append("<h1>").append(escapeHtml(resume.getTitle())).append("</h1>");
        html.append("</div>");

        // 기본 정보
        if (resume.getBasicInfo() != null) {
            html.append("<div class='section'>");
            html.append("<h2>개인 정보</h2>");

            if (resume.getBasicInfo().getPhone() != null) {
                html.append("<p><strong>전화:</strong> ").append(escapeHtml(resume.getBasicInfo().getPhone())).append("</p>");
            }
            if (resume.getBasicInfo().getAddress() != null) {
                html.append("<p><strong>주소:</strong> ").append(escapeHtml(resume.getBasicInfo().getAddress())).append("</p>");
            }
            if (resume.getBasicInfo().getIntroduction() != null) {
                html.append("<div class='introduction'>");
                html.append("<strong>자기소개</strong>");
                html.append("<p>").append(escapeHtml(resume.getBasicInfo().getIntroduction())).append("</p>");
                html.append("</div>");
            }
            html.append("</div>");
        }

        // 학력
        if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
            html.append("<div class='section'>");
            html.append("<h2>학력</h2>");
            resume.getEducations().forEach(edu -> {
                html.append("<div class='item'>");
                html.append("<h3>").append(escapeHtml(edu.getSchoolName())).append("</h3>");
                if (edu.getMajor() != null) {
                    html.append("<p><strong>전공:</strong> ").append(escapeHtml(edu.getMajor())).append("</p>");
                }
                if (edu.getDegree() != null) {
                    html.append("<p><strong>학위:</strong> ").append(escapeHtml(edu.getDegree())).append("</p>");
                }
                html.append("<p><strong>기간:</strong> ");
                if (edu.getStartDate() != null) {
                    html.append(edu.getStartDate().format(dateFormatter));
                }
                html.append(" ~ ");
                if (edu.getEndDate() != null) {
                    html.append(edu.getEndDate().format(dateFormatter));
                }
                html.append("</p>");
                if (edu.getStatus() != null) {
                    html.append("<p><strong>상태:</strong> ").append(escapeHtml(edu.getStatus())).append("</p>");
                }
                html.append("</div>");
            });
            html.append("</div>");
        }

        // 경력
        if (resume.getExperiences() != null && !resume.getExperiences().isEmpty()) {
            html.append("<div class='section'>");
            html.append("<h2>경력</h2>");
            resume.getExperiences().forEach(exp -> {
                html.append("<div class='item'>");
                html.append("<h3>").append(escapeHtml(exp.getCompanyName())).append("</h3>");
                if (exp.getPosition() != null) {
                    html.append("<p><strong>직책:</strong> ").append(escapeHtml(exp.getPosition())).append("</p>");
                }
                if (exp.getDepartment() != null) {
                    html.append("<p><strong>부서:</strong> ").append(escapeHtml(exp.getDepartment())).append("</p>");
                }
                html.append("<p><strong>기간:</strong> ");
                if (exp.getStartDate() != null) {
                    html.append(exp.getStartDate().format(dateFormatter));
                }
                html.append(" ~ ");
                if (exp.getEndDate() != null) {
                    html.append(exp.getEndDate().format(dateFormatter));
                } else {
                    html.append("재직중");
                }
                html.append("</p>");
                if (exp.getDescription() != null) {
                    html.append("<p><strong>업무 내용:</strong></p>");
                    html.append("<p>").append(escapeHtml(exp.getDescription())).append("</p>");
                }
                html.append("</div>");
            });
            html.append("</div>");
        }

        // 기술스택
        if (resume.getSkills() != null && !resume.getSkills().isEmpty()) {
            html.append("<div class='section'>");
            html.append("<h2>기술스택 &amp; 자격증</h2>");
            html.append("<div class='skills-container'>");
            resume.getSkills().forEach(skill -> {
                html.append("<span class='skill-badge'>");
                html.append(escapeHtml(skill.getSkillName()));
                if (skill.getProficiency() != null) {
                    html.append(" (").append(escapeHtml(skill.getProficiency())).append(")");
                }
                html.append("</span>");
            });
            html.append("</div>");
            html.append("</div>");
        }

        html.append("</div>"); // resume-container
        html.append("</body></html>");

        return html.toString();
    }

    private String getCssStyles(String templateType) {
        // 템플릿 타입에 따라 다른 스타일 적용
        if ("CLASSIC".equals(templateType)) {
            return getClassicStyles();
        } else if ("MINIMAL".equals(templateType)) {
            return getMinimalStyles();
        } else {
            return getModernStyles();
        }
    }

    private String getModernStyles() {
        return """
            @page { size: A4; margin: 20mm; }
            body { font-family: 'Malgun Gothic', sans-serif; color: #333; line-height: 1.6; }
            .resume-container { max-width: 800px; margin: 0 auto; }
            .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); 
                      color: white; padding: 30px; text-align: center; margin-bottom: 30px; }
            .header h1 { margin: 0; font-size: 32px; }
            .section { margin-bottom: 30px; page-break-inside: avoid; }
            .section h2 { color: #667eea; border-bottom: 2px solid #667eea; 
                         padding-bottom: 10px; margin-bottom: 20px; font-size: 24px; }
            .item { margin-bottom: 20px; padding: 15px; background: #f8f9fa; border-radius: 5px; }
            .item h3 { color: #333; margin: 0 0 10px 0; font-size: 20px; }
            .item p { margin: 5px 0; }
            .introduction { margin-top: 10px; padding: 15px; background: #f0f0f0; border-radius: 5px; }
            .skills-container { display: flex; flex-wrap: wrap; gap: 10px; }
            .skill-badge { display: inline-block; background: #667eea; color: white; 
                          padding: 5px 15px; border-radius: 15px; font-size: 14px; }
            strong { font-weight: 600; }
            """;
    }

    private String getClassicStyles() {
        return """
            @page { size: A4; margin: 20mm; }
            body { font-family: 'Times New Roman', serif; color: #000; line-height: 1.8; }
            .resume-container { max-width: 800px; margin: 0 auto; }
            .header { border-bottom: 3px solid #000; padding: 20px 0; text-align: center; margin-bottom: 30px; }
            .header h1 { margin: 0; font-size: 36px; font-weight: bold; }
            .section { margin-bottom: 30px; page-break-inside: avoid; }
            .section h2 { font-size: 22px; font-weight: bold; border-bottom: 1px solid #000; 
                         padding-bottom: 5px; margin-bottom: 15px; }
            .item { margin-bottom: 20px; }
            .item h3 { font-size: 18px; margin: 0 0 10px 0; font-weight: bold; }
            .item p { margin: 5px 0; }
            .introduction { margin-top: 10px; padding: 10px; border-left: 3px solid #000; }
            .skills-container { display: flex; flex-wrap: wrap; gap: 10px; }
            .skill-badge { display: inline-block; border: 1px solid #000; 
                          padding: 5px 10px; border-radius: 3px; font-size: 14px; }
            strong { font-weight: bold; }
            """;
    }

    private String getMinimalStyles() {
        return """
            @page { size: A4; margin: 25mm; }
            body { font-family: 'Helvetica', 'Arial', sans-serif; color: #333; line-height: 1.7; }
            .resume-container { max-width: 750px; margin: 0 auto; }
            .header { padding: 20px 0; margin-bottom: 40px; }
            .header h1 { margin: 0; font-size: 32px; font-weight: 300; letter-spacing: 1px; }
            .section { margin-bottom: 35px; page-break-inside: avoid; }
            .section h2 { font-size: 20px; font-weight: 500; margin-bottom: 20px; 
                         letter-spacing: 0.5px; }
            .item { margin-bottom: 20px; }
            .item h3 { font-size: 18px; margin: 0 0 8px 0; font-weight: 500; }
            .item p { margin: 3px 0; font-size: 14px; }
            .introduction { margin-top: 10px; font-size: 14px; line-height: 1.6; }
            .skills-container { display: flex; flex-wrap: wrap; gap: 8px; }
            .skill-badge { display: inline-block; background: #f0f0f0; 
                          padding: 4px 12px; font-size: 13px; }
            strong { font-weight: 500; }
            """;
    }

    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;")
                .replace("\n", "<br/>");
    }
}