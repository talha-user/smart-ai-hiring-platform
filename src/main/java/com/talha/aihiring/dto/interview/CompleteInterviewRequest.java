package com.talha.aihiring.dto.interview;

import java.util.List;

public record CompleteInterviewRequest(
        List<AnswerDto> answers
) {
}
