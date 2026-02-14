package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.InterviewResponse;
import com.talha.aihiring.entity.User;

import java.util.UUID;

public interface InterviewService {
    public InterviewResponse generate(UUID resumeId,
                                      UUID jobRoleId,
                                      UUID userId);
}
