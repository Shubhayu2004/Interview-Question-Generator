package com.example.demo.dto;

import java.util.List;

public class QuestionResponse {
    private List<InterviewQuestion> technical;
    private List<InterviewQuestion> behavioral;
    private Long generationId;

    public QuestionResponse() {
    }

    public QuestionResponse(List<InterviewQuestion> technical, List<InterviewQuestion> behavioral, Long generationId) {
        this.technical = technical;
        this.behavioral = behavioral;
        this.generationId = generationId;
    }

    public List<InterviewQuestion> getTechnical() {
        return technical;
    }

    public void setTechnical(List<InterviewQuestion> technical) {
        this.technical = technical;
    }

    public List<InterviewQuestion> getBehavioral() {
        return behavioral;
    }

    public void setBehavioral(List<InterviewQuestion> behavioral) {
        this.behavioral = behavioral;
    }

    public Long getGenerationId() {
        return generationId;
    }

    public void setGenerationId(Long generationId) {
        this.generationId = generationId;
    }
}

