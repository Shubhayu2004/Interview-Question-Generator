package com.example.demo.controller;

import com.example.demo.dto.QuestionRequest;
import com.example.demo.dto.QuestionResponse;
import com.example.demo.service.QuestionGenerationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class QuestionController {

    @Autowired
    private QuestionGenerationService questionGenerationService;

    @PostMapping("/generate")
    public ResponseEntity<?> generateQuestions(@Valid @RequestBody QuestionRequest request) {
        try {
            QuestionResponse response = questionGenerationService.generateAndSaveQuestions(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to generate questions: " + e.getMessage()));
        }
    }
}

