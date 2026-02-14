package com.talha.aihiring.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiDemoAnswerGenerator {
    private final ChatModel chatModel;

    public String generateAnswer(String question, String difficulty) {

        String prompt = """
            You are a software engineer candidate answering an interview question.

            Question:
            %s

            Difficulty: %s

            Provide a concise but technically correct answer.
            Do NOT overexplain.
            Sound like a real candidate, not a textbook.
            """
                .formatted(question, difficulty);

        return chatModel.call(prompt);
    }
}
