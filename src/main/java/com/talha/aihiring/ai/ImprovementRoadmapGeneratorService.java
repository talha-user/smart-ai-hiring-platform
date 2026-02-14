package com.talha.aihiring.ai;

import com.talha.aihiring.entity.Interview;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImprovementRoadmapGeneratorService {

    private final ChatModel chatModel;

    public String generatePlan(
            Interview interview,
            List<String> missingSkills
    ) {

        if ("SHORTLIST".equals(interview.getFinalDecision())) {
            return null;
        }

        String prompt = """
            Candidate missed the following skills:
            %s

            Generate a practical improvement roadmap.
            Include:
            - Skills to learn
            - Resources
            - Estimated timeline
            Keep it concise.
            """
                .formatted(String.join(", ", missingSkills));

        return chatModel.call(prompt);
    }
}
