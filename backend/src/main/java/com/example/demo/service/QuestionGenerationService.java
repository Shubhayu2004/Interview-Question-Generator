package com.example.demo.service;

import com.example.demo.dto.QuestionRequest;
import com.example.demo.dto.QuestionResponse;
import com.example.demo.model.QuestionGeneration;
import com.example.demo.repository.QuestionGenerationRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QuestionGenerationService {

    @Autowired
    private OpenAIService openAIService;

    @Autowired
    private QuestionGenerationRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    @Transactional
    public QuestionResponse generateAndSaveQuestions(QuestionRequest request) {
        // Generate questions using OpenAI
        QuestionResponse response = openAIService.generateQuestions(
                request.getRole(),
                request.getTopic(),
                request.getDifficulty(),
                request.getIncludeAnswers()
        );

        // Save to database
        QuestionGeneration generation = new QuestionGeneration();
        generation.setRole(request.getRole());
        generation.setTopic(request.getTopic());
        generation.setDifficulty(request.getDifficulty());
        generation.setIncludeAnswers(request.getIncludeAnswers());

        try {
            String questionsJson = objectMapper.writeValueAsString(response);
            generation.setQuestions(questionsJson);
            generation = repository.save(generation);
            response.setGenerationId(generation.getId());
        } catch (Exception e) {
            throw new RuntimeException("Failed to save questions to database: " + e.getMessage(), e);
        }

        return response;
    }
}

