package com.talha.aihiring.controller;

import com.talha.aihiring.dto.interview.CompleteInterviewRequest;
import com.talha.aihiring.dto.interview.InterviewCompletionResponse;
import com.talha.aihiring.service.InterviewCompletionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewCompletionController {
    private final InterviewCompletionService interviewCompletionService;

    @PostMapping("/{interviewId}/complete")
    public ResponseEntity<InterviewCompletionResponse> complete(@PathVariable UUID interviewId,
                                                                @RequestBody CompleteInterviewRequest request){
        return ResponseEntity.ok(interviewCompletionService.complete(interviewId, request));
    }
}
