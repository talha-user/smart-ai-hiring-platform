package com.talha.aihiring.ai;

import com.talha.aihiring.entity.Interview;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecruiterSummaryGeneratorService {
    private final ChatModel chatModel;

    public String generateSummary(Interview interview) {

        String prompt = """
            You are an experienced technical recruiter.

            Resume match percentage: %s
            Interview score: %s
            Final decision: %s

            Write a concise recruiter summary
            highlighting strengths and concerns.
            Max 4 lines.
            """
                .formatted(
                        interview.getMatchPercentage(),
                        interview.getFinalScore(),
                        interview.getFinalDecision()
                );

        return chatModel.call(prompt);
    }
}
