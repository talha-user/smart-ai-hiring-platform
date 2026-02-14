package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.InterviewStrategy;

import java.util.List;
import java.util.Set;

public interface InterviewStrategySelectorService {
    public InterviewStrategy select(long matchPercentage,
                                    Set<String> missingSkills, List<String> mustHave);
}
