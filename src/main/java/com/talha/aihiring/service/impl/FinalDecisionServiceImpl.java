package com.talha.aihiring.service.impl;

import com.talha.aihiring.dto.interview.DecisionResult;
import com.talha.aihiring.entity.Interview;
import com.talha.aihiring.repository.InterviewRepository;
import com.talha.aihiring.service.FinalDecisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FinalDecisionServiceImpl implements FinalDecisionService {
    private final InterviewRepository interviewRepository;

    public DecisionResult decideAndPersist(UUID interviewId) {

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        if (interview.getFinalScore() == null ||
                interview.getMatchPercentage() == 0) {
            throw new RuntimeException("Interview not yet completed");
        }

        double resumeScore = interview.getMatchPercentage();
        double interviewScore = interview.getFinalScore();

        // Weights
        double overallScore =
                (0.4 * resumeScore) +
                        (0.6 * interviewScore);

        String decision;
        String confidence;
        List<String> reasons = new ArrayList<>();

        if (overallScore >= 75) {
            decision = "SHORTLIST";
            confidence = "HIGH";
            reasons.add("Strong interview performance");
            reasons.add("Meets required skills");
        } else if (overallScore >= 60) {
            decision = "HOLD";
            confidence = "MEDIUM";
            reasons.add("Moderate interview performance");
            reasons.add("Some skill gaps identified");
        } else {
            decision = "REJECT";
            confidence = "LOW";
            reasons.add("Low interview score");
            reasons.add("Does not meet hiring threshold");
        }
        // Persist on Interview
        interview.setFinalDecision(decision);
        interview.setConfidence(confidence);

        interviewRepository.save(interview);

        return new DecisionResult(
                decision,
                confidence,
                round(overallScore),
                reasons
        );
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

}
