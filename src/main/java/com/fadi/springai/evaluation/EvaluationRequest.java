package com.fadi.springai.evaluation;

import jakarta.validation.constraints.NotBlank;

public record EvaluationRequest(
        @NotBlank(message = "resumeText is required")
        String resumeText,
        @NotBlank(message = "jobDescriptionText is required")
        String jobDescriptionText
) {
}
