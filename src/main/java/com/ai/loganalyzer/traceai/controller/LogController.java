package com.ai.loganalyzer.traceai.controller;


import com.ai.loganalyzer.traceai.entity.Analysis;
import com.ai.loganalyzer.traceai.repository.AnalysisRepository;
import com.ai.loganalyzer.traceai.service.AnalysisService;
import com.ai.loganalyzer.traceai.service.LogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/logs")
public class LogController {

    private final LogService logService;
    private final AnalysisService analysisService;


    public LogController(LogService logService, AnalysisService analysisService ) {
        this.logService = logService;
        this.analysisService = analysisService;

    }

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<Long> upload(@RequestParam("file") MultipartFile file) {
        Long id = logService.uploadLog(file);
        return ResponseEntity.ok(id);
    }

    @PostMapping("/raw")
    public String analyzeRaw(@RequestBody String logs) {
        return analysisService.analyzeRaw(logs);
    }

}
