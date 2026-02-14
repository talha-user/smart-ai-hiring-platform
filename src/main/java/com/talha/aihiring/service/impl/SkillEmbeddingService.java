package com.talha.aihiring.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class SkillEmbeddingService {
    private final EmbeddingModel embeddingModel;

    private final Map<String, float[]> cache = new ConcurrentHashMap<>();

    public double similarity(String skillA, String skillB){
        float[] vecA = embed(skillA);
        float[] vecB = embed(skillB);

        return cosineSimilarity(vecA, vecB);
    }

    private double cosineSimilarity(float[] a, float[] b) {
        double dot = 0, normA = 0, normB = 0;

        for(int i=0; i<a.length; i++){
            dot += a[i] * b[i];
            normA += a[i] * a[i];
            normB += b[i] * b[i];
        }
        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    private float[] embed(String text) {
        return cache.computeIfAbsent(text, t -> embeddingModel.embed(t));
    }
}
