package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;
import com.talha.aihiring.dto.job_role.JobRoleMatchResponse;

import java.util.UUID;

public interface SkillMatchingService {

    JobRoleMatchResponse match(UUID resumeId, UUID jobRoleId);
}
