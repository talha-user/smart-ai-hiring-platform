package com.talha.aihiring.dto.interview;

import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;

import java.util.List;
import java.util.UUID;

public record InterviewResponse(
        UUID interviewId,
        String strategy,
        Long matchPercentage,
        List<InterviewQuestionDto> questions
) {
}

