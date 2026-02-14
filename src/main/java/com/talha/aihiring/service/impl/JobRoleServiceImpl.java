package com.talha.aihiring.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.dto.job_role.CreateJobRoleRequest;
import com.talha.aihiring.dto.job_role.JobRoleResponse;
import com.talha.aihiring.dto.job_role.JobRoleSkills;
import com.talha.aihiring.entity.JobRole;
import com.talha.aihiring.repository.JobRoleRepository;
import com.talha.aihiring.service.JobRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobRoleServiceImpl implements JobRoleService {
    private final JobRoleRepository jobRoleRepository;
    private final ObjectMapper objectMapper;
    @Override
    public UUID create(CreateJobRoleRequest request) {
        JobRole jobRole = new JobRole();
        jobRole.setTitle(request.title());
        jobRole.setExperienceLevel(request.experienceLevel());
        jobRole.setDescription(request.description());

        //Convert DTO -> JsonNode (contract enforced here)
        JsonNode skillsJson = objectMapper.valueToTree(request.requiredSkills());
        jobRole.setRequiredSkills(skillsJson);

        jobRoleRepository.save(jobRole);
        return jobRole.getId();
    }

    @Override
    public JobRoleResponse getById(UUID id) {
        JobRole jobRole = jobRoleRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Job role not found"));
        JobRoleSkills skills;
        try{
            skills = objectMapper.treeToValue(jobRole.getRequiredSkills(), JobRoleSkills.class);
        }catch (Exception e){
            throw new RuntimeException("Invalid job role skills format", e);
        }
        return new JobRoleResponse(
                jobRole.getId(),
                jobRole.getTitle(),
                jobRole.getExperienceLevel(),
                skills,
                jobRole.getDescription()
        );
    }
}
