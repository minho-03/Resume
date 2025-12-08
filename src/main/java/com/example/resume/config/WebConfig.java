package com.example.resume.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:8080")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowCredentials(true);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 현재 작업 디렉토리의 절대 경로 가져오기
        String uploadPath = new File("uploads/profiles").getAbsolutePath();

        System.out.println("=== 업로드 경로 설정 ===");
        System.out.println("Upload Path: " + uploadPath);

        // 업로드된 파일에 접근할 수 있도록 설정
        registry.addResourceHandler("/uploads/profiles/**")
                .addResourceLocations("file:" + uploadPath + "/");
    }
}