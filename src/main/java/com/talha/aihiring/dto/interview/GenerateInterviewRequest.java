package com.talha.aihiring.dto.interview;

import java.util.UUID;

public record GenerateInterviewRequest(
        UUID resumeId,
        UUID jobRoleId,
        UUID userId
) {
}
