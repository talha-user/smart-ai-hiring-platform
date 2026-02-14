package com.talha.aihiring.dto.interview;

import java.util.List;
import java.util.UUID;

public record FinalHiringResponse(
        UUID interviewId,
        String decision,
        String confidence,
        Double overallScore,
        String recruiterSummary,
        String improvementPlan
) {
}
