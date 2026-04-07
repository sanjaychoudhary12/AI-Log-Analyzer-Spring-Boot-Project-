package com.ai.loganalyzer.traceai.service;

import com.ai.loganalyzer.traceai.ai.AiService;
import com.ai.loganalyzer.traceai.entity.Analysis;
import com.ai.loganalyzer.traceai.entity.LogFile;
import com.ai.loganalyzer.traceai.parser.LogParser;
import com.ai.loganalyzer.traceai.repository.AnalysisRepository;
import com.ai.loganalyzer.traceai.repository.LogFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalysisService {

    private final LogParser parser;
    private final AiService aiService;
    private final AnalysisRepository analysisRepository;
    private final LogFileRepository logFileRepository;

    public String analyze(Long logId) {

        // 1️⃣ Fetch log from DB
        LogFile logFile = logFileRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("Log not found"));

        // 2️⃣ Extract important logs
        List<String> logs = parser.extractImportantLogs(logFile.getFilePath());

        System.out.println("Extracted logs: " + logs);

        System.out.println("FILE PATH FROM DB: " + logFile.getFilePath());

        System.out.println("DB FILE PATH: " + logFile.getFilePath());

        // 3️⃣ Call AI
        String aiResponse = aiService.analyzeLogs(logs);


        String summary = "";
        String rootCause = "";
        String suggestion = "";
        String severity = "";

        String[] lines = aiResponse.split("\n");

        for (String line : lines) {
            if (line.startsWith("Summary:")) {
                summary = line.replace("Summary:", "").trim();
            } else if (line.startsWith("Root Cause:")) {
                rootCause = line.replace("Root Cause:", "").trim();
            } else if (line.startsWith("Suggestion:")) {
                suggestion = line.replace("Suggestion:", "").trim();
            } else if (line.startsWith("Severity:")) {
                severity = line.replace("Severity:", "").trim();
            }
        }
        // 4️⃣ Save result
//        Analysis analysis = new Analysis();
//        analysis.setLogId(logId);
//        analysis.setSummary(aiResponse);
//
//        analysisRepository.save(analysis);

       // Analysis analysis = new Analysis();
        Analysis analysis = analysisRepository.findByLogId(logId)
                .orElse(new Analysis());
        analysis.setLogId(logId);
        analysis.setSummary(summary);
        analysis.setRootCause(rootCause);
        analysis.setSuggestion(suggestion);
        analysis.setSeverity(severity);

        analysisRepository.save(analysis);

        return "Analysis completed";
    }

    public String analyzeRaw(String rawLogs) {

        List<String> logs = Arrays.stream(rawLogs.split("\n"))
                .filter(line -> line.contains("ERROR") || line.contains("Exception"))
                .toList();

        System.out.println("Filtered Logs: " + logs);

        String aiResponse = aiService.analyzeLogs(logs);

        return aiResponse;
    }
}