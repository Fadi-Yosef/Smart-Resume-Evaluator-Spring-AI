package com.fadi.springai.evaluation;

import com.fadi.springai.privacy.PiiRedactionService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class ResumeEvaluationService {

    private final ChatClient chatClient;
    private final PiiRedactionService piiRedactionService;
    private final String userPromptTemplate;

    public ResumeEvaluationService(
            ChatClient chatClient,
            PiiRedactionService piiRedactionService,
            @Value("classpath:prompts/user-evaluation.txt") Resource userPrompt) throws IOException {
        this.chatClient = chatClient;
        this.piiRedactionService = piiRedactionService;
        this.userPromptTemplate = userPrompt.getContentAsString(StandardCharsets.UTF_8);
    }

    public ResumeEvaluation evaluate(String resumeText, String jobDescriptionText) {
        if (resumeText == null || resumeText.isBlank()) {
            throw new IllegalArgumentException("Resume text is required");
        }
        if (jobDescriptionText == null || jobDescriptionText.isBlank()) {
            throw new IllegalArgumentException("Job description text is required");
        }

        String redactedResume = piiRedactionService.redact(resumeText);
        String redactedJobDescription = piiRedactionService.redact(jobDescriptionText);

        ResumeEvaluation evaluation = chatClient.prompt()
                .user(user -> user.text(userPromptTemplate)
                        .param("resumeText", redactedResume)
                        .param("jobDescriptionText", redactedJobDescription))
                .call()
                .entity(ResumeEvaluation.class, spec -> spec
                        .useProviderStructuredOutput()
                        .validateSchema());

        if (evaluation == null) {
            throw new IllegalStateException("The model did not return a structured evaluation");
        }
        return evaluation;
    }
}
