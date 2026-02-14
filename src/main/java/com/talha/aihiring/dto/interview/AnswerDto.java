package com.talha.aihiring.dto.interview;

import java.util.UUID;

public record AnswerDto(
        UUID questionId,
        String answer
) {
}
