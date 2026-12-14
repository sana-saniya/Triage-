package com.example.triage.service;

import com.example.triage.dto.TriageRequest;
import com.example.triage.dto.TriageResponse;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class TriageService {

    private static final Set<String> URGENT_TERMS = Set.of(
        "urgent", "down", "outage", "broken", "critical", "fail", "error", "security"
    );

    private static final Set<String> POSITIVE_TERMS = Set.of(
        "thank", "great", "resolved", "good", "happy", "awesome"
    );

    public TriageResponse process(TriageRequest request) {
        String content = ((request.getSubject() != null ? request.getSubject() : "") + " " + 
                          (request.getDescription() != null ? request.getDescription() : "")).toLowerCase();

        int score = 30; // Base score
        String sentiment = "NEUTRAL";

        long urgentMatches = URGENT_TERMS.stream().filter(content::contains).count();
        long positiveMatches = POSITIVE_TERMS.stream().filter(content::contains).count();

        if (urgentMatches > 0) {
            sentiment = "URGENT";
            score += (int) (urgentMatches * 25);
        } else if (positiveMatches > 0) {
            sentiment = "POSITIVE";
            score -= 10;
        }

        // Clamp score between 1 and 100
        score = Math.min(100, Math.max(1, score));

        String summary = String.format(
            "Java Engine Triage: Classified as %s with priority score %d/100.",
            sentiment, score
        );

        return new TriageResponse(request.getCaseId(), sentiment, score, summary);
    }
}