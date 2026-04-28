package com.aireumeanalyzer.airesumeanalyzer.controller;


import com.aireumeanalyzer.airesumeanalyzer.dto.ResumeAnalysisResponse;
import com.aireumeanalyzer.airesumeanalyzer.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping(value = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResumeAnalysisResponse analyzeResume(@RequestParam("file") MultipartFile file) {
        return resumeService.analyzeResume(file);
    }
}