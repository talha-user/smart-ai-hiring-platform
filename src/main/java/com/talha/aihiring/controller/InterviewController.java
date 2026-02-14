package com.talha.aihiring.controller;

import com.talha.aihiring.dto.interview.GenerateInterviewRequest;
import com.talha.aihiring.dto.interview.InterviewResponse;
import com.talha.aihiring.entity.User;
import com.talha.aihiring.service.InterviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {
    private final InterviewService interviewService;

    @PostMapping("/generate")
    public ResponseEntity<InterviewResponse> generate(
            @RequestBody GenerateInterviewRequest request) {
        return ResponseEntity.ok(interviewService.generate(request.resumeId(),
                request.jobRoleId(), request.userId()));

    }
}
