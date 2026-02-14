package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.InterviewStrategy;
import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;

import java.util.List;

public interface InterviewQuestionGeneratorService {
    public List<InterviewQuestionDto> generate(String roleTitle,
                                               String experienceLevel,
                                               InterviewStrategy strategy);
}
