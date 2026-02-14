package com.talha.aihiring.service.impl;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SkillNormalizer {
    private static final Map<String, String> ALIASES = Map.of(
            "js", "javascript",
            "postgres", "PostgreSQL"
    );
    public String normalize(String skill){
        if(skill == null || skill.isBlank()) return "";

        String cleaned = skill.toLowerCase().replaceAll("[^a-z0-9]", "");
        return ALIASES.getOrDefault(cleaned, cleaned);
    }
}
