package com.aireumeanalyzer.airesumeanalyzer.service;

import com.aireumeanalyzer.airesumeanalyzer.dto.ResumeAnalysisResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    private final ResumeTextExtractor resumeTextExtractor;
    private final AiResumeAnalyzerService aiResumeAnalyzerService;

    public ResumeAnalysisResponse analyzeResume(MultipartFile file) {

        validateFile(file);

        String resumeText = resumeTextExtractor.extractText(file);

        if (resumeText == null || resumeText.isBlank()) {
            throw new RuntimeException("No readable text found in resume");
        }

        return aiResumeAnalyzerService.analyze(resumeText);
    }

    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Resume file is empty");
        }

        String fileName = file.getOriginalFilename();

        if (fileName == null) {
            throw new RuntimeException("Invalid file name");
        }

        String lowerFileName = fileName.toLowerCase();

        if (!lowerFileName.endsWith(".pdf") && !lowerFileName.endsWith(".docx")) {
            throw new RuntimeException("Only PDF and DOCX files are allowed");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new RuntimeException("File size must be less than 5 MB");
        }
    }
}