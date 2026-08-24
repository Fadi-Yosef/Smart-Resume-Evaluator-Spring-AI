# Workshop 1: Building a Smart Resume Evaluator

Backend API that compares a resume with a job description and returns a structured `ResumeEvaluation`.

## Run

Set your OpenAI key **only when starting the app**:

```powershell
$env:OPENAI_API_KEY="sk-your-key"
.\mvnw.cmd spring-boot:run
```

## Endpoints

JSON text:

`POST /api/evaluations` (`application/json`)

```json
{
  "resumeText": "...",
  "jobDescriptionText": "..."
}
```

PDF and/or text (optional assignment):

`POST /api/evaluations` (`multipart/form-data`)

- `resumeFile` or `resumeText`
- `jobDescriptionFile` or `jobDescriptionText`

Sensitive data (email, phone, address, Swedish personal identity number) is replaced with `[REDACTED]` before the model is called.
