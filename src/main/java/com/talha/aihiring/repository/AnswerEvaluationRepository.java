package com.talha.aihiring.repository;

import com.talha.aihiring.entity.AnswerEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AnswerEvaluationRepository extends JpaRepository<AnswerEvaluation, UUID> {
    List<AnswerEvaluation> findByQuestionInterviewId(UUID interviewId);
}
