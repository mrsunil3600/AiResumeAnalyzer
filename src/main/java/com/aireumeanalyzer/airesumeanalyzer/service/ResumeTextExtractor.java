package com.aireumeanalyzer.airesumeanalyzer.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ResumeTextExtractor {

    public String extractText(MultipartFile file) {
        String fileName = file.getOriginalFilename();

        try {
            if (fileName != null && fileName.toLowerCase().endsWith(".pdf")) {
                return extractFromPdf(file);
            }

            if (fileName != null && fileName.toLowerCase().endsWith(".docx")) {
                return extractFromDocx(file);
            }

            throw new RuntimeException("Only PDF and DOCX files are allowed");

        } catch (IOException e) {
            throw new RuntimeException("Failed to extract text from resume");
        }
    }

    private String extractFromPdf(MultipartFile file) throws IOException {
        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    private String extractFromDocx(MultipartFile file) throws IOException {
        try (
                XWPFDocument document = new XWPFDocument(file.getInputStream());
                XWPFWordExtractor extractor = new XWPFWordExtractor(document)
        ) {
            return extractor.getText();
        }
    }
}