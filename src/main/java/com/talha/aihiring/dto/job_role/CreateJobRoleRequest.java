package com.talha.aihiring.dto.job_role;

public record CreateJobRoleRequest(
        String title,
        String experienceLevel,
        JobRoleSkills requiredSkills,
        String description
) {
}
