package com.talha.aihiring.service.impl;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.dto.interview.QuestionEvaluationDto;
import com.talha.aihiring.entity.AnswerEvaluation;
import com.talha.aihiring.entity.InterviewQuestion;
import com.talha.aihiring.service.AnswerEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnswerEvaluationServiceImpl implements AnswerEvaluationService {

    private final ChatModel chatModel;
    private final ObjectMapper objectMapper;

    public QuestionEvaluationDto evaluate(
            InterviewQuestion question,
            String candidateAnswer
    ) {

        String prompt = """
            You are a strict technical interviewer.

            Question:
            %s

            Candidate Answer:
            %s

            Score from 0 to 10.
            Return STRICT JSON only:

            {
              "score": number,
              "feedback": "short technical feedback"
            }
            """.formatted(
                question.getQuestionText(),
                candidateAnswer
        );

        String response = chatModel.call(prompt);

        try {
            JsonNode node = objectMapper.readTree(response);

            return new QuestionEvaluationDto(
                    question.getId(),
                    node.get("score").asDouble(),
                    node.get("feedback").asText()
            );

        } catch (Exception e) {
            throw new RuntimeException("AI response parsing failed", e);
        }
    }
}
