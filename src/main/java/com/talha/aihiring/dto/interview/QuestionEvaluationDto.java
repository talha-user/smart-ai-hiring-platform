package com.talha.aihiring.dto.interview;

import java.util.UUID;

public record QuestionEvaluationDto(
        UUID questionId,
        Double score,
        String feedback
) {
}
