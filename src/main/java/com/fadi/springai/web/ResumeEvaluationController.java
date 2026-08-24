package com.fadi.springai.web;

import com.fadi.springai.document.PdfTextExtractor;
import com.fadi.springai.evaluation.EvaluationRequest;
import com.fadi.springai.evaluation.ResumeEvaluation;
import com.fadi.springai.evaluation.ResumeEvaluationService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/evaluations")
public class ResumeEvaluationController {

    private final ResumeEvaluationService resumeEvaluationService;
    private final PdfTextExtractor pdfTextExtractor;

    public ResumeEvaluationController(
            ResumeEvaluationService resumeEvaluationService,
            PdfTextExtractor pdfTextExtractor) {
        this.resumeEvaluationService = resumeEvaluationService;
        this.pdfTextExtractor = pdfTextExtractor;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResumeEvaluation evaluateText(@Valid @RequestBody EvaluationRequest request) {
        return resumeEvaluationService.evaluate(request.resumeText(), request.jobDescriptionText());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResumeEvaluation evaluateDocuments(
            @RequestPart(value = "resumeFile", required = false) MultipartFile resumeFile,
            @RequestPart(value = "jobDescriptionFile", required = false) MultipartFile jobDescriptionFile,
            @RequestParam(value = "resumeText", required = false) String resumeText,
            @RequestParam(value = "jobDescriptionText", required = false) String jobDescriptionText) {
        String resume = resolveInput(resumeFile, resumeText, "resume");
        String jobDescription = resolveInput(jobDescriptionFile, jobDescriptionText, "job description");
        return resumeEvaluationService.evaluate(resume, jobDescription);
    }

    private String resolveInput(MultipartFile file, String text, String label) {
        boolean hasFile = file != null && !file.isEmpty();
        boolean hasText = text != null && !text.isBlank();
        if (!hasFile && !hasText) {
            throw new IllegalArgumentException("Provide the " + label + " as text or as a PDF file");
        }
        if (hasFile) {
            return pdfTextExtractor.extract(file);
        }
        return text;
    }
}
