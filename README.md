# AI Resume Analyzer

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-blue?style=for-the-badge)
![Gemini API](https://img.shields.io/badge/Gemini-AI%20Analysis-purple?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-black?style=for-the-badge)

A Spring Boot based backend API that analyzes resumes with AI and returns an ATS-style report. Upload a PDF or DOCX resume, the service extracts readable text, sends it to Gemini AI, and returns a clean JSON response with score, summary, strengths, weaknesses, missing skills, and improvement suggestions.

---

## Project Preview

```text
Resume Upload
     |
     v
PDF / DOCX Text Extraction
     |
     v
Gemini AI Resume Analysis
     |
     v
ATS Score + Suggestions JSON
```

---

## Features

- Upload resume files using a REST API.
- Supports PDF and DOCX resume formats.
- Extracts resume text using Apache PDFBox and Apache POI.
- Sends resume text to Gemini AI for professional analysis.
- Returns structured JSON output.
- Provides ATS score from 0 to 100.
- Highlights resume strengths and weaknesses.
- Suggests missing skills and practical improvements.
- Validates empty files, invalid file types, and oversized uploads.
- Global exception handling with clean error responses.
- CORS enabled for frontend integration.

---

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Backend Framework | Spring Boot 4.0.6 |
| Build Tool | Maven |
| REST API | Spring Web MVC |
| AI Integration | Gemini Generate Content API |
| HTTP Client | Spring WebClient |
| PDF Parsing | Apache PDFBox |
| DOCX Parsing | Apache POI |
| Validation | Spring Validation |
| Boilerplate Reduction | Lombok |

---

## API Flow

1. Client uploads a resume file to `/api/resume/analyze`.
2. Backend validates file size, file type, and file content.
3. Text is extracted from PDF or DOCX.
4. Extracted resume text is passed to Gemini AI with a strict JSON prompt.
5. Gemini response is parsed into `ResumeAnalysisResponse`.
6. Final ATS analysis is returned as JSON.

---

## Folder Structure

```text
AiResumeAnalyzer/
|-- src/
|   |-- main/
|   |   |-- java/com/aireumeanalyzer/airesumeanalyzer/
|   |   |   |-- config/
|   |   |   |   `-- WebClientConfig.java
|   |   |   |-- controller/
|   |   |   |   `-- ResumeController.java
|   |   |   |-- dto/
|   |   |   |   |-- ErrorResponse.java
|   |   |   |   `-- ResumeAnalysisResponse.java
|   |   |   |-- exception/
|   |   |   |   `-- GlobalExceptionHandler.java
|   |   |   |-- service/
|   |   |   |   |-- AiResumeAnalyzerService.java
|   |   |   |   |-- ResumeService.java
|   |   |   |   `-- ResumeTextExtractor.java
|   |   |   `-- AiResumeAnalyzerApplication.java
|   |   `-- resources/
|   |       `-- application.properties
|   `-- test/
|-- pom.xml
|-- mvnw
|-- mvnw.cmd
`-- README.md
```

---

## Prerequisites

Before running this project, make sure you have:

- Java 21 installed
- Maven installed, or use the included Maven wrapper
- Gemini API key
- Postman, Insomnia, cURL, or any frontend client for testing

Check Java version:

```bash
java -version
```

---

## Gemini API Setup

Open:

```text
src/main/resources/application.properties
```

Update your Gemini API key:

```properties
gemini.api.key=YOUR_GEMINI_API_KEY
gemini.api.url=https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent
```

Current server config:

```properties
server.address=0.0.0.0
server.port=8080
spring.servlet.multipart.max-file-size=5MB
spring.servlet.multipart.max-request-size=5MB
```

Important: Do not commit your real API key to GitHub. Use environment variables or a local ignored config file for production projects.

---

## Run Locally

Clone the repository:

```bash
git clone https://github.com/your-username/AiResumeAnalyzer.git
cd AiResumeAnalyzer
```

Run with Maven wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API will start at:

```text
http://localhost:8080
```

---

## Build Project

```bash
./mvnw clean package
```

On Windows:

```bash
mvnw.cmd clean package
```

Generated JAR:

```text
target/AiResumeAnalyzer-0.0.1-SNAPSHOT.jar
```

Run the JAR:

```bash
java -jar target/AiResumeAnalyzer-0.0.1-SNAPSHOT.jar
```

---

## API Documentation

### Analyze Resume

Uploads a resume file and returns AI-powered ATS analysis.

```http
POST /api/resume/analyze
Content-Type: multipart/form-data
```

Request field:

| Field | Type | Required | Description |
| --- | --- | --- | --- |
| file | File | Yes | Resume file in PDF or DOCX format |

Supported file types:

- `.pdf`
- `.docx`

Maximum file size:

```text
5 MB
```

---

## cURL Example

```bash
curl -X POST http://localhost:8080/api/resume/analyze \
  -F "file=@resume.pdf"
```

Windows PowerShell:

```powershell
curl.exe -X POST "http://localhost:8080/api/resume/analyze" `
  -F "file=@resume.pdf"
```

---

## Sample Success Response

```json
{
  "score": 82,
  "summary": "A strong backend developer resume with clear technical experience and project exposure.",
  "strengths": [
    "Good Java and Spring Boot experience",
    "Clear project-based learning",
    "Relevant backend API development skills"
  ],
  "weaknesses": [
    "Limited measurable achievements",
    "Needs stronger keyword optimization"
  ],
  "missingSkills": [
    "Docker",
    "CI/CD",
    "Cloud deployment"
  ],
  "improvements": [
    "Add quantified project impact",
    "Include deployment and testing details",
    "Improve ATS keywords for target roles"
  ]
}
```

---

## Sample Error Response

```json
{
  "timestamp": "2026-04-28T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Only PDF and DOCX files are allowed"
}
```

For files larger than 5 MB:

```json
{
  "timestamp": "2026-04-28T10:30:00",
  "status": 413,
  "error": "Payload Too Large",
  "message": "File size must be less than 5 MB"
}
```

---

## Postman Testing

1. Select `POST` request.
2. Enter URL:

```text
http://localhost:8080/api/resume/analyze
```

3. Go to `Body`.
4. Select `form-data`.
5. Add key `file`.
6. Change key type from `Text` to `File`.
7. Upload a `.pdf` or `.docx` resume.
8. Click `Send`.

---

## Configuration Summary

| Property | Description | Default |
| --- | --- | --- |
| `server.port` | Application port | `8080` |
| `server.address` | Server bind address | `0.0.0.0` |
| `spring.servlet.multipart.max-file-size` | Max single file size | `5MB` |
| `spring.servlet.multipart.max-request-size` | Max multipart request size | `5MB` |
| `gemini.api.key` | Gemini API key | Required |
| `gemini.api.url` | Gemini endpoint URL | Gemini Flash latest |

---

## Core Classes

| File | Responsibility |
| --- | --- |
| `ResumeController.java` | Exposes resume analysis REST endpoint |
| `ResumeService.java` | Handles validation and analysis workflow |
| `ResumeTextExtractor.java` | Extracts text from PDF and DOCX files |
| `AiResumeAnalyzerService.java` | Calls Gemini API and parses AI JSON response |
| `ResumeAnalysisResponse.java` | Success response DTO |
| `ErrorResponse.java` | Error response DTO |
| `GlobalExceptionHandler.java` | Centralized exception handling |
| `WebClientConfig.java` | WebClient bean configuration |

---

## GitHub Upload Guide

Initialize Git:

```bash
git init
git add .
git commit -m "Initial commit: AI Resume Analyzer"
```

Add your GitHub repository:

```bash
git remote add origin https://github.com/your-username/AiResumeAnalyzer.git
git branch -M main
git push -u origin main
```

Recommended files to keep out of GitHub:

```text
target/
.idea/
*.log
application-local.properties
```

Also make sure your real Gemini API key is never pushed.

---

## Future Improvements

- Add a frontend upload dashboard.
- Add job description matching.
- Add resume keyword comparison.
- Add downloadable PDF analysis report.
- Add authentication for user-specific resume history.
- Store previous analysis results in a database.
- Add Docker support.
- Add Swagger/OpenAPI documentation.
- Add unit and integration tests for resume parsing and API responses.

---

## License

This project is open-source and available under the MIT License.

---

## Author

Built by `your-name`.

Replace `your-name` and GitHub repository links before publishing.
