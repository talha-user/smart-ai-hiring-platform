package com.talha.aihiring.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.dto.job_role.JobRoleMatchResponse;
import com.talha.aihiring.dto.job_role.JobRoleSkills;
import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;
import com.talha.aihiring.entity.JobRole;
import com.talha.aihiring.entity.Resume;
import com.talha.aihiring.repository.JobRoleRepository;
import com.talha.aihiring.repository.ResumeRepository;
import com.talha.aihiring.service.SkillMatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillMatchingServiceImpl implements SkillMatchingService {

    private final ResumeRepository resumeRepository;
    private final JobRoleRepository jobRoleRepository;
    private final ObjectMapper objectMapper;
    private final SkillNormalizer skillNormalizer;
    private final SkillEmbeddingService embeddingService;

    private static final double SEMANTIC_THRESHOLD = 0.85;

    @Override
    public JobRoleMatchResponse match(UUID jobRoleId, UUID resumeId) {

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        JobRole jobRole = jobRoleRepository.findById(jobRoleId)
                .orElseThrow(() -> new RuntimeException("Job role not found"));

        // Extract raw skills
        Set<String> resumeSkillsRaw = extractSkills(resume.getParsedJson());
        JobRoleSkills roleSkills = parseJobRoleSkills(jobRole.getRequiredSkills());

        List<String> mustHaveRaw = roleSkills.mustHave();
        List<String> goodToHaveRaw = roleSkills.goodToHave();

        // Normalize once
        Set<String> normalizedResume =
                resumeSkillsRaw.stream()
                        .map(skillNormalizer::normalize)
                        .collect(Collectors.toSet());

        Set<String> normalizedMustHave =
                mustHaveRaw.stream()
                        .map(skillNormalizer::normalize)
                        .collect(Collectors.toSet());

        Set<String> normalizedGoodToHave =
                goodToHaveRaw.stream()
                        .map(skillNormalizer::normalize)
                        .collect(Collectors.toSet());

        // Exact match (O(n))
        Set<String> matchedNormalized = new HashSet<>(normalizedMustHave);
        matchedNormalized.retainAll(normalizedResume);

        // Semantic fallback only for unmatched
        Set<String> unmatchedRequired = new HashSet<>(normalizedMustHave);
        unmatchedRequired.removeAll(matchedNormalized);

        for (String required : unmatchedRequired) {

            for (String resumeSkill : normalizedResume) {

                double similarity =
                        embeddingService.similarity(required, resumeSkill);

                if (similarity >= SEMANTIC_THRESHOLD) {
                    matchedNormalized.add(required);
                    break;
                }
            }
        }

        // Convert matched normalized back to original mustHave names
        Set<String> matched =
                mustHaveRaw.stream()
                        .filter(skill ->
                                matchedNormalized.contains(
                                        skillNormalizer.normalize(skill)))
                        .collect(Collectors.toSet());

        // Missing = mustHave - matched
        Set<String> missing = new HashSet<>(mustHaveRaw);
        missing.removeAll(matched);

        // Strengths (goodToHave matches)
        Set<String> strengths =
                goodToHaveRaw.stream()
                        .filter(skill ->
                                normalizedResume.contains(
                                        skillNormalizer.normalize(skill)))
                        .collect(Collectors.toSet());

        long matchPercentage = mustHaveRaw.isEmpty()
                ? 0
                : Math.round(
                (double) matched.size() / mustHaveRaw.size() * 100
        );

        return new JobRoleMatchResponse(
                matchPercentage,
                matched,
                missing,
                strengths
        );
    }

    private JobRoleSkills parseJobRoleSkills(JsonNode json) {
        try {
            return objectMapper.treeToValue(json, JobRoleSkills.class);
        } catch (Exception e) {
            throw new RuntimeException("Invalid job role skills format", e);
        }
    }

    private Set<String> extractSkills(JsonNode parsedJson) {

        Set<String> skills = new HashSet<>();

        parsedJson.path("Skills")
                .forEach(node -> skills.add(node.asText()));

        parsedJson.path("Technologies")
                .forEach(node -> skills.add(node.asText()));

        return skills;
    }
}
