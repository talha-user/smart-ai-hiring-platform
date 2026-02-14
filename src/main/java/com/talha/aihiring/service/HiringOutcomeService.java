package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.FinalHiringResponse;

import java.util.UUID;

public interface HiringOutcomeService {
    public FinalHiringResponse finalizeHiring(UUID interviewId);
}
