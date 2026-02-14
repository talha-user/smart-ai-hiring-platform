package com.talha.aihiring.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.dto.interview.InterviewStrategy;
import com.talha.aihiring.dto.interview_question.InterviewQuestionDto;
import com.talha.aihiring.service.InterviewQuestionGeneratorService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InterviewQuestionGeneratorServiceImpl implements InterviewQuestionGeneratorService {
    private final ChatModel chatModel;
    private final ObjectMapper objectMapper;

    public List<InterviewQuestionDto> generate(String roleTitle,
                                               String experienceLevel,
                                               InterviewStrategy strategy) {

            String prompt = """
            You are a technical interviewer.

            Role: %s
            Experience Level: %s
            Strategy: %s

            Skills to focus:
            %s

            Generate 3 interview questions per skill.

            Return strict JSON array:
            [
              {
                "skills": "",
                "difficulty": "",
                "type": "",
                "question": ""
              }
            ]
            """.formatted(
                    roleTitle,
                    experienceLevel,
                    strategy.type(),
                    strategy.skillsToFocus()
            );

            String response = chatModel.call(prompt);

            try {
                return objectMapper.readValue(
                        response,
                        new TypeReference<List<InterviewQuestionDto>>() {}
                );
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse AI response", e);
            }
        }

    }
