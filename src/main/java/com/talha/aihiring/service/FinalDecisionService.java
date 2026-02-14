package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.DecisionResult;


import java.util.UUID;

public interface FinalDecisionService {
    public DecisionResult decideAndPersist(UUID interviewId);
}
