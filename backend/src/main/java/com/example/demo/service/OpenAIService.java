package com.example.demo.service;

import com.example.demo.dto.OpenAIRequest;
import com.example.demo.dto.OpenAIResponse;
import com.example.demo.dto.InterviewQuestion;
import com.example.demo.dto.QuestionResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import jakarta.annotation.PostConstruct;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OpenAIService {

    private WebClient webClient;
    private final ObjectMapper objectMapper;

    @Value("${openai.api.key:}")
    private String apiKey;

    @Value("${openai.api.url:https://api.openai.com/v1/chat/completions}")
    private String apiUrl;

    public OpenAIService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @jakarta.annotation.PostConstruct
    public void init() {
        this.webClient = WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public QuestionResponse generateQuestions(String role, String topic, String difficulty, Boolean includeAnswers) {
        if (apiKey == null || apiKey.isEmpty() || apiKey.trim().isEmpty()) {
            throw new RuntimeException("OpenAI API key is not configured. Please set the OPENAI_API_KEY environment variable and restart the backend.");
        }
        
        String prompt = buildPrompt(role, topic, difficulty, includeAnswers);
        
        OpenAIRequest request = new OpenAIRequest();
        request.setModel("gpt-3.5-turbo");
        request.setTemperature(0.7);
        
        OpenAIRequest.Message message = new OpenAIRequest.Message();
        message.setRole("user");
        message.setContent(prompt);
        request.setMessages(List.of(message));

        try {
            String authHeader = "Bearer " + apiKey.trim();
            OpenAIResponse response = webClient.post()
                    .uri(apiUrl)
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(OpenAIResponse.class)
                    .block();

            if (response != null && response.getChoices() != null && !response.getChoices().isEmpty()) {
                String content = response.getChoices().get(0).getMessage().getContent();
                return parseResponse(content);
            }

            throw new RuntimeException("Failed to generate questions from OpenAI");
        } catch (Exception e) {
            throw new RuntimeException("Error calling OpenAI API: " + e.getMessage(), e);
        }
    }

    private String buildPrompt(String role, String topic, String difficulty, Boolean includeAnswers) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("Generate 5 technical interview questions for a ").append(role)
              .append(" position focusing on ").append(topic)
              .append(" at ").append(difficulty).append(" level.\n")
              .append("Also generate 3 behavioral interview questions for the same role.\n");
        
        if (includeAnswers != null && includeAnswers) {
            prompt.append("Include sample answers for each question.\n");
        }
        
        prompt.append("\nFormat the response as a JSON object with the following structure:\n")
              .append("{\n")
              .append("  \"technical\": [\n")
              .append("    {\"question\": \"...\", \"answer\": \"...\"}\n")
              .append("  ],\n")
              .append("  \"behavioral\": [\n")
              .append("    {\"question\": \"...\", \"answer\": \"...\"}\n")
              .append("  ]\n")
              .append("}\n")
              .append("\nReturn ONLY the JSON object, no additional text.");

        return prompt.toString();
    }

    private QuestionResponse parseResponse(String content) {
        try {
            // Extract JSON from response (in case there's extra text)
            String jsonContent = content.trim();
            int jsonStart = jsonContent.indexOf("{");
            int jsonEnd = jsonContent.lastIndexOf("}") + 1;
            
            if (jsonStart >= 0 && jsonEnd > jsonStart) {
                jsonContent = jsonContent.substring(jsonStart, jsonEnd);
            }

            Map<String, Object> responseMap = objectMapper.readValue(jsonContent, new TypeReference<Map<String, Object>>() {});
            
            List<InterviewQuestion> technical = parseQuestions(responseMap.get("technical"));
            List<InterviewQuestion> behavioral = parseQuestions(responseMap.get("behavioral"));

            // Ensure we have exactly 5 technical and 3 behavioral
            technical = technical.stream().limit(5).collect(Collectors.toList());
            behavioral = behavioral.stream().limit(3).collect(Collectors.toList());

            return new QuestionResponse(technical, behavioral, null);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse OpenAI response: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    private List<InterviewQuestion> parseQuestions(Object questionsObj) {
        List<InterviewQuestion> questions = new ArrayList<>();
        
        if (questionsObj instanceof List) {
            List<Map<String, Object>> questionsList = (List<Map<String, Object>>) questionsObj;
            for (Map<String, Object> q : questionsList) {
                InterviewQuestion question = new InterviewQuestion();
                question.setQuestion((String) q.get("question"));
                if (q.containsKey("answer") && q.get("answer") != null) {
                    question.setAnswer((String) q.get("answer"));
                }
                questions.add(question);
            }
        }
        
        return questions;
    }
}

