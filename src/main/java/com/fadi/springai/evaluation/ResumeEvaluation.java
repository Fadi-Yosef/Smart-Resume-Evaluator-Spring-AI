package com.fadi.springai.evaluation;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonClassDescription("Structured evaluation of how well a resume matches a job description")
public record ResumeEvaluation(
        @JsonPropertyDescription("Overall match score from 0 (no fit) to 100 (excellent fit)")
        int matchScore,
        @JsonPropertyDescription("Short recruiter-style summary of the candidate's overall fit")
        String summary,
        @JsonPropertyDescription("Concrete strengths and matching experience found in the resume")
        List<String> strengths,
        @JsonPropertyDescription("Required or strongly preferred skills that are missing or not evidenced")
        List<String> missingSkills,
        @JsonPropertyDescription("Clear, actionable suggestions the candidate can use to improve the match")
        List<String> actionableFeedback
) {
}
