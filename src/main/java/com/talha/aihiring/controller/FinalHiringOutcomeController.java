package com.talha.aihiring.controller;

import com.talha.aihiring.dto.interview.FinalHiringResponse;
import com.talha.aihiring.service.HiringOutcomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hiring")
public class FinalHiringOutcomeController {
    private final HiringOutcomeService hiringOutcomeService;

    @PostMapping("/finalize/{interviewId}")
    public ResponseEntity<FinalHiringResponse> finalizeHiring(@PathVariable UUID interviewId){
        return ResponseEntity.ok(hiringOutcomeService.finalizeHiring(interviewId));
    }
}
