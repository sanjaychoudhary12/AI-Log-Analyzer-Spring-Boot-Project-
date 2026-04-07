package com.ai.loganalyzer.traceai.controller;


import com.ai.loganalyzer.traceai.entity.Analysis;
import com.ai.loganalyzer.traceai.repository.AnalysisRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    private final com.ai.loganalyzer.traceai.service.AnalysisService analysisService;

    private final AnalysisRepository analysisRepository;

    public AnalysisController(com.ai.loganalyzer.traceai.service.AnalysisService analysisService , AnalysisRepository analysisRepository) {
        this.analysisService = analysisService;
        this.analysisRepository = analysisRepository;
    }

    @PostMapping("/{logId}")
    public String analyze(@PathVariable Long logId) {
        return analysisService.analyze(logId);
    }

    @GetMapping("/{logId}")
    public Analysis getAnalysis(@PathVariable Long logId) {
        return analysisRepository.findByLogId(logId).orElseThrow(() -> new RuntimeException("Analysis not found"));
    }
}

