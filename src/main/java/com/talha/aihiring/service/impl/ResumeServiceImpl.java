package com.talha.aihiring.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.talha.aihiring.ai.ResumeAiClient;
import com.talha.aihiring.entity.Resume;
import com.talha.aihiring.entity.User;
import com.talha.aihiring.repository.ResumeRepository;
import com.talha.aihiring.repository.UserRepository;
import com.talha.aihiring.service.ResumeService;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl implements ResumeService {
    private final UserRepository userRepository;
    private final PdfExtractor pdfExtractor;
    private final ResumeAiClient resumeAiClient;
    private final ResumeRepository resumeRepository;
    private final ObjectMapper objectMapper;

    @Override
    public UUID uploadAndParse(MultipartFile file, UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() ->
                new RuntimeException("User not found"));
        String resumeText = pdfExtractor.extract(file);
        log.info("RESUME TEXT:\n{}", resumeText);
        String json = resumeAiClient.parseResume(resumeText);
        log.info("JSON TEXT FROM LLM:\n{}", json);

        JsonNode parsedJson;
        try{
            parsedJson = objectMapper.readTree(json);
            log.info("PARSED JSON :\n{}", parsedJson);
        }catch(Exception e){
            throw new RuntimeException("Invalid JSON from LLM", e);
        }

        Resume resume = new Resume();
        resume.setUser(user);
        resume.setRawText(resumeText);
        resume.setParsedJson(parsedJson);

        resumeRepository.save(resume);
        return resume.getId();
    }
}
