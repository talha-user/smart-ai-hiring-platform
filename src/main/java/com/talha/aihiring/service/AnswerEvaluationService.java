package com.talha.aihiring.service;

import com.talha.aihiring.dto.interview.QuestionEvaluationDto;
import com.talha.aihiring.entity.InterviewQuestion;

public interface AnswerEvaluationService {
    public QuestionEvaluationDto evaluate(InterviewQuestion question,
                                          String candidateAnswer);
}
