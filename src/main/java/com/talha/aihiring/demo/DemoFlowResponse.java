package com.talha.aihiring.demo;

import java.util.UUID;

public record DemoFlowResponse(
        UUID interviewId,
        String decision,
        String confidence,
        Double overallScore,
        String recruiterSummary,
        String improvementPlan
) {
}
