package com.talha.aihiring.service.impl;

import com.talha.aihiring.dto.interview.InterviewStrategy;
import com.talha.aihiring.service.InterviewStrategySelectorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class InterviewStrategySelectorServiceImpl implements InterviewStrategySelectorService {

        public InterviewStrategy select(long matchPercentage,
                                        Set<String> missingSkills,
                                        List<String> mustHaveSkills) {

            if (matchPercentage < 70) {
                return new InterviewStrategy(
                        "GAP",
                        new ArrayList<>(missingSkills)
                );
            }

            if (matchPercentage < 100) {
                List<String> focus = new ArrayList<>();
                focus.addAll(missingSkills);
                focus.addAll(
                        mustHaveSkills.stream()
                                .limit(2)
                                .toList()
                );
                return new InterviewStrategy("MIXED", focus);
            }

            return new InterviewStrategy(
                    "DEPTH",
                    mustHaveSkills
            );
        }
    }
