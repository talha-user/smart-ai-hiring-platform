package com.talha.aihiring.controller;

import com.talha.aihiring.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;

    @PostMapping("/upload")
    public ResponseEntity<UUID> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam UUID userId
            ){
        UUID resumeId = resumeService.uploadAndParse(file, userId);
        return ResponseEntity.ok(resumeId);
    }
}
