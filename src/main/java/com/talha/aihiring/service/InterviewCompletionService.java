package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.CompleteInterviewRequest;
import com.talha.aihiring.dto.interview.InterviewCompletionResponse;

import java.util.UUID;

public interface InterviewCompletionService {
    public InterviewCompletionResponse complete(UUID interviewID,
                                                CompleteInterviewRequest request);
}
