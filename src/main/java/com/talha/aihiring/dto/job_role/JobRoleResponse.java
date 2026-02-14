package com.talha.aihiring.dto.job_role;

import java.util.UUID;

public record JobRoleResponse(
        UUID id,
        String title,
        String experienceLevel,
        JobRoleSkills requiredSkills,
        String description
) {
}
