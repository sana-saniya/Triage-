package com.example.triage.dto;

public class TriageResponse {
    private String caseId;
    private String sentiment;
    private int priorityScore;
    private String summary;

    public TriageResponse(String caseId, String sentiment, int priorityScore, String summary) {
        this.caseId = caseId;
        this.sentiment = sentiment;
        this.priorityScore = priorityScore;
        this.summary = summary;
    }

    public String getCaseId() { return caseId; }
    public String getSentiment() { return sentiment; }
    public int getPriorityScore() { return priorityScore; }
    public String getSummary() { return summary; }
}