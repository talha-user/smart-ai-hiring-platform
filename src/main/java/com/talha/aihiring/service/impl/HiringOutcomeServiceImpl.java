package com.talha.aihiring.service.impl;

import com.talha.aihiring.ai.ImprovementRoadmapGeneratorService;
import com.talha.aihiring.ai.RecruiterSummaryGeneratorService;
import com.talha.aihiring.dto.interview.DecisionResult;
import com.talha.aihiring.dto.interview.FinalHiringResponse;
import com.talha.aihiring.entity.Interview;
import com.talha.aihiring.repository.InterviewRepository;
import com.talha.aihiring.service.FinalDecisionService;
import com.talha.aihiring.service.HiringOutcomeService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HiringOutcomeServiceImpl implements HiringOutcomeService {
    private final InterviewRepository interviewRepository;
    private final FinalDecisionService decisionService;
    private final RecruiterSummaryGeneratorService summaryService;
    private final ImprovementRoadmapGeneratorService roadmapService;


    @Transactional
    @Override
    public FinalHiringResponse finalizeHiring(UUID interviewId) {

        DecisionResult decision = decisionService.decideAndPersist(interviewId);

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow();

        // Recruiter summary
        String summary = summaryService.generateSummary(interview);
        interview.setRecruiterSummary(summary);

        // Missing skills for roadmap
        List<String> missingSkills = Arrays.asList(interview.getMissingSkills().split(","));

        String roadmap =
                roadmapService.generatePlan(interview, missingSkills);

        interview.setImprovementPlan(roadmap);

        interviewRepository.save(interview);

        return new FinalHiringResponse(
                interview.getId(),
                decision.decision(),
                decision.confidence(),
                decision.overallScore(),
                summary,
                roadmap
        );
    }

}
