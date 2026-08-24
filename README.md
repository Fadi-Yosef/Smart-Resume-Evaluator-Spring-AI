# Workshop 1: Building a Smart Resume Evaluator

Spring Boot API that compares a **resume** with a **job description** and returns a structured `ResumeEvaluation` using Spring AI.

## Features

- Recruiter **system prompt** (persona)
- Dynamic **prompt template** with `{resumeText}` and `{jobDescriptionText}`
- Structured response mapped to a Java record (`matchScore`, `summary`, `strengths`, `missingSkills`, `actionableFeedback`)
- Optional **PDF upload** (Apache PDFBox) for resume and/or job description
- **PII redaction** (email, phone, address, Swedish personal identity number → `[REDACTED]`) before calling the model

## Requirements

- Java 21+
- Maven Wrapper (`mvnw` / `mvnw.cmd`)
- OpenAI API key (set as an environment variable — never commit it)

## Run

```powershell
$env:OPENAI_API_KEY="sk-your-key"
.\mvnw.cmd spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints

### Text evaluation

`POST /api/evaluations`  
`Content-Type: application/json`

```json
{
  "resumeText": "...",
  "jobDescriptionText": "..."
}
```

### PDF and/or text (optional)

`POST /api/evaluations`  
`Content-Type: multipart/form-data`

| Field | Description |
| --- | --- |
| `resumeFile` or `resumeText` | Resume as PDF or plain text |
| `jobDescriptionFile` or `jobDescriptionText` | Job description as PDF or plain text |

You can mix PDF and text (for example PDF resume + text job description).

### Example response

```json
{
  "matchScore": 60,
  "summary": "...",
  "strengths": ["..."],
  "missingSkills": ["..."],
  "actionableFeedback": ["..."]
}
```

## Quick test

Open `evaluate.http` in IntelliJ and run the sample request, or use PowerShell:

```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/evaluations -Method POST -ContentType "application/json" -Body '{
  "resumeText": "Java developer with Spring Boot and PostgreSQL.",
  "jobDescriptionText": "Senior Java Engineer. Required: Java, Spring Boot, Docker, Kubernetes."
}' | ConvertTo-Json -Depth 6
```

## Project structure

```
src/main/java/com/fadi/springai/
  config/       ChatClient + system prompt
  evaluation/   Service, request/response models
  document/     PDF text extraction
  privacy/      PII redaction
  web/          REST controller + error handling
src/main/resources/prompts/
  system-recruiter.txt
  user-evaluation.txt
```

## Security note

Do not put your OpenAI API key in source files or GitHub. Use `OPENAI_API_KEY` in your local environment or IntelliJ run configuration only.
