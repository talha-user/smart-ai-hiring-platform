package com.talha.aihiring.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.dto.job_role.JobRoleMatchResponse;
import com.talha.aihiring.dto.job_role.JobRoleSkills;
import com.talha.aihiring.dto.interview.InterviewResponse;
import com.talha.aihiring.dto.interview.InterviewStrategy;
import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;
import com.talha.aihiring.entity.Interview;
import com.talha.aihiring.entity.InterviewQuestion;
import com.talha.aihiring.entity.JobRole;
import com.talha.aihiring.entity.User;
import com.talha.aihiring.repository.*;
import com.talha.aihiring.service.InterviewQuestionGeneratorService;
import com.talha.aihiring.service.InterviewService;
import com.talha.aihiring.service.InterviewStrategySelectorService;
import com.talha.aihiring.service.SkillMatchingService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InterviewServiceImpl implements InterviewService {

    private final SkillMatchingService skillMatchingService;
    private final InterviewStrategySelectorService strategySelector;
    private final InterviewQuestionGeneratorService questionGenerator;

    private final InterviewRepository interviewRepository;
    private final InterviewQuestionRepository questionRepository;
    private final JobRoleRepository jobRoleRepository;
    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    private final ObjectMapper objectMapper;

    @Transactional
    @Override
    public InterviewResponse generate(UUID resumeId,
                                      UUID jobRoleId,
                                      UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() ->
                new RuntimeException("User not found"));

        // 1️⃣ Match skills
        JobRoleMatchResponse matchResult =
                skillMatchingService.match(jobRoleId, resumeId);

        JobRole jobRole = jobRoleRepository.findById(jobRoleId)
                .orElseThrow();

        // 2️⃣ Extract must-have from JSONB
        JobRoleSkills roleSkills =
                objectMapper.convertValue(
                        jobRole.getRequiredSkills(),
                        JobRoleSkills.class
                );

        // 3️⃣ Select strategy
        InterviewStrategy strategy =
                strategySelector.select(
                        matchResult.matchPercentage(),
                        matchResult.missingSkills(),
                        roleSkills.mustHave()
                );

        // 4️⃣ Generate AI questions
        List<InterviewQuestionDto> questions =
                questionGenerator.generate(
                        jobRole.getTitle(),
                        jobRole.getExperienceLevel(),
                        strategy
                );

        // 5️⃣ Create Interview
        Interview interview = new Interview();
        interview.setUser(user);
        interview.setJobRole(jobRole);
        interview.setStatus(Interview.Status.CREATED);
        interview.setStrategy(strategy.type());
        interview.setMatchPercentage(matchResult.matchPercentage());
        interview.setMissingSkills(
                String.join(",", matchResult.missingSkills())
        );

        interviewRepository.save(interview);

        // 6️⃣ Save questions
        for (InterviewQuestionDto q : questions) {
            InterviewQuestion entity = new InterviewQuestion();
            entity.setInterview(interview);
            entity.setQuestionText(q.question());
            entity.setTopic(q.skills());
            entity.setDifficulty(q.difficulty());
            questionRepository.save(entity);
        }

        return new InterviewResponse(
                interview.getId(),
                strategy.type(),
                matchResult.matchPercentage(),
                questions
        );
    }
}
