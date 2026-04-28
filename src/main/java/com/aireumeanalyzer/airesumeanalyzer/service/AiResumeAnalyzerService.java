package com.aireumeanalyzer.airesumeanalyzer.service;

import com.aireumeanalyzer.airesumeanalyzer.dto.ResumeAnalysisResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiResumeAnalyzerService {

    private final WebClient webClient;
    private  final ObjectMapper objectMapper;
    @Value("${gemini.api.url}")
    private String apiUrl;

    @Value("${gemini.api.key}")
    private String apiKey;

    public ResumeAnalysisResponse analyze(String resumeText) {

        String prompt = """
        You are an expert ATS resume analyzer.

        Analyze the resume and return STRICT JSON ONLY:

        {
          "score": number (0-100 ATS score),
          "summary": "short professional summary",
          "strengths": ["point1", "point2"],
          "weaknesses": ["point1", "point2"],
          "missingSkills": ["skill1", "skill2"],
          "improvements": ["point1", "point2"]
        }

        Rules:
        - Do NOT add markdown
        - Do NOT add ```json
        - Only return valid JSON
        - Keep points short and professional

        Resume:
        """ + resumeText;

        Map response = webClient.post()
                .uri(apiUrl)
                .header("Content-Type", "application/json")
                .header("X-goog-api-key", apiKey)
                .bodyValue(Map.of(
                        "contents", List.of(
                                Map.of(
                                        "parts", List.of(
                                                Map.of("text", prompt)
                                        )
                                )
                        )
                ))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        String aiText = extractTextFromResponse(response);
//Use this if want to check the ai output
//        System.out.println("AI Raw Response:");
//        System.out.println(aiText);

        return parseAiResponse(aiText);
    }

    private String extractTextFromResponse(Map response) {
        try {
            List candidates = (List) response.get("candidates");
            Map firstCandidate = (Map) candidates.get(0);

            Map content = (Map) firstCandidate.get("content");
            List parts = (List) content.get("parts");

            Map firstPart = (Map) parts.get(0);

            return firstPart.get("text").toString();

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response");
        }
    }

    private ResumeAnalysisResponse parseAiResponse(String aiText) {
        try {
            String cleanedJson = aiText
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            return objectMapper.readValue(cleanedJson, ResumeAnalysisResponse.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to convert AI response into JSON");
        }
    }
}