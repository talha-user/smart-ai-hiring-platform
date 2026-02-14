package com.talha.aihiring.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ResumeAiClient {
    private final ResourceLoader resourceLoader;
    private final ChatClient chatClient;

    public String parseResume(String resumeText){
//        Resource resource = resourceLoader.getResource("classpath:prompts/resume-parse.st");
//        PromptTemplate template = new PromptTemplate(resource);
//        String promptText = template.render(
//                Map.of("resume", resumeText));
        String prompt = """
                You are an intelligent resume analyzer.
                
                Instructions:
                - Infer skills even if not explicitly listed
                - Normalize skill names (e.g., "Spring" → "Spring Boot")
                - If information is implied, include it
                - Do NOT hallucinate experience that is not present
                
                Return JSON in this exact format:
                {
                  "Skills": [string],
                  "Technologies": [string],
                  "Projects": [
                    {
                      "name": string,
                      "description": string
                    }
                  ]
                }
                
                Example:
                
                Resume:
                "Built REST APIs using Java and Spring Boot"
                
                Output:
                {
                  "Skills": ["Java", "Spring Boot"],
                  "Technologies": ["REST"],
                  "Projects": []
                }
                
                Resume text:
                %s
                """.formatted(resumeText);
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
