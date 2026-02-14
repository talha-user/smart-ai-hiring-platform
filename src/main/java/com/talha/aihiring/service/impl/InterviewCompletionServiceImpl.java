package com.talha.aihiring.service.impl;

import com.talha.aihiring.dto.interview.AnswerDto;
import com.talha.aihiring.dto.interview.CompleteInterviewRequest;
import com.talha.aihiring.dto.interview.InterviewCompletionResponse;
import com.talha.aihiring.dto.interview.QuestionEvaluationDto;
import com.talha.aihiring.entity.AnswerEvaluation;
import com.talha.aihiring.entity.Interview;
import com.talha.aihiring.entity.InterviewQuestion;
import com.talha.aihiring.repository.AnswerEvaluationRepository;
import com.talha.aihiring.repository.InterviewQuestionRepository;
import com.talha.aihiring.repository.InterviewRepository;
import com.talha.aihiring.service.AnswerEvaluationService;
import com.talha.aihiring.service.InterviewCompletionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InterviewCompletionServiceImpl implements InterviewCompletionService {
        private final InterviewRepository interviewRepository;
        private final InterviewQuestionRepository questionRepository;
        private final AnswerEvaluationRepository evaluationRepository;
        private final AnswerEvaluationService evaluationService;
    @Override
    public InterviewCompletionResponse complete(UUID interviewId, CompleteInterviewRequest request) {


            Interview interview = interviewRepository.findById(interviewId)
                    .orElseThrow(() -> new RuntimeException("Interview not found"));

            double totalScore = 0;
            List<QuestionEvaluationDto> evaluations = new ArrayList<>();

            for (AnswerDto answerDto : request.answers()) {

                InterviewQuestion question =
                        questionRepository.findById(answerDto.questionId())
                                .orElseThrow(() -> new RuntimeException("Question not found"));

                // 1️⃣ AI evaluation
                QuestionEvaluationDto evaluation =
                        evaluationService.evaluate(question, answerDto.answer());

                // 2️⃣ Persist AnswerEvaluation entity
                AnswerEvaluation entity = new AnswerEvaluation();
                entity.setQuestion(question);
                entity.setAnswer(answerDto.answer());
                entity.setAiScore(evaluation.score());
                entity.setFeedback(evaluation.feedback());

                evaluationRepository.save(entity);

                totalScore += evaluation.score();
                evaluations.add(evaluation);
            }

            // 3️⃣ Calculate average score
            double finalScore = evaluations.isEmpty()
                    ? 0
                    : Math.round((totalScore / evaluations.size()) * 100) / 100.0;

            // 4️⃣ Update Interview
            interview.setFinalScore(finalScore);
            interview.setStatus(Interview.Status.COMPLETED);

            interviewRepository.save(interview);

            return new InterviewCompletionResponse(
                    interview.getId(),
                    interview.getStatus().name(),
                    finalScore,
                    evaluations,
                    generateSummary(finalScore)
            );
        }

        private String generateSummary(double score) {

            if (score >= 8)
                return "Excellent technical performance.";

            if (score >= 6)
                return "Good understanding with minor gaps.";

            if (score >= 4)
                return "Moderate understanding. Needs improvement.";

            return "Insufficient technical depth.";
        }

    }
