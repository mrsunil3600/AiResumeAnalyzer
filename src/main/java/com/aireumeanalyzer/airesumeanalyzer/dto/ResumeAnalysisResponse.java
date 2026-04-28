package com.aireumeanalyzer.airesumeanalyzer.dto;

import java.util.List;

public record ResumeAnalysisResponse(
        int score,
        String summary,
        List<String> strengths,
        List<String> weaknesses,
        List<String> missingSkills,
        List<String> improvements
) {
}