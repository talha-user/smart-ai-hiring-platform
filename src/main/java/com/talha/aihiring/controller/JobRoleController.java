package com.talha.aihiring.controller;

import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;
import com.talha.aihiring.dto.job_role.CreateJobRoleRequest;
import com.talha.aihiring.dto.job_role.JobRoleMatchResponse;
import com.talha.aihiring.dto.job_role.JobRoleResponse;
import com.talha.aihiring.service.JobRoleService;
import com.talha.aihiring.service.SkillMatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/job-roles")
public class JobRoleController {
    private final SkillMatchingService skillMatchingService;
    private final JobRoleService jobRoleService;
    //Create Job Role
    @PostMapping
    public ResponseEntity<UUID> createJobRole(@RequestBody CreateJobRoleRequest request){
        UUID jobRoleId = jobRoleService.create(request);
        return  ResponseEntity.status(HttpStatus.CREATED).body(jobRoleId);
    }
    //Get Job Role
    @GetMapping("/{id}")
    public ResponseEntity<JobRoleResponse> getJobRole(@PathVariable UUID id){
        return ResponseEntity.ok(jobRoleService.getById(id));
    }
    //Match Resume with Job Role
    @GetMapping("/{jobRoleId}/match/{resumeId}")
    public ResponseEntity<JobRoleMatchResponse> match(
            @PathVariable UUID jobRoleId,
            @PathVariable UUID resumeId
    ){
        return ResponseEntity.ok(skillMatchingService.match(jobRoleId, resumeId));
    }
}
