package com.talha.aihiring.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface ResumeService {
    UUID uploadAndParse(MultipartFile file, UUID userId);
}
