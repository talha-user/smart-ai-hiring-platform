package com.talha.aihiring.dto.interview;

import java.util.List;
import java.util.UUID;

public record InterviewCompletionResponse(
        UUID interviewId,
        String status,
        Double finalScore,
        List<QuestionEvaluationDto> evaluations,
        String summary
) {
}
