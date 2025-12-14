package com.example.demo.repository;

import com.example.demo.model.QuestionGeneration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionGenerationRepository extends JpaRepository<QuestionGeneration, Long> {
}

