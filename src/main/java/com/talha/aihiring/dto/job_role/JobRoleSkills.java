package com.talha.aihiring.dto.job_role;

import java.util.List;

public record JobRoleSkills(
        List<String> mustHave,
        List<String> goodToHave
) {
}
