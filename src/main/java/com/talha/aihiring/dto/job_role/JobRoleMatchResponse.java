package com.talha.aihiring.dto.job_role;

import java.util.Set;

public record JobRoleMatchResponse(
        long matchPercentage,
        Set<String> matchedSkills,
        Set<String> missingSkills,
        Set<String> strengths
) { }
