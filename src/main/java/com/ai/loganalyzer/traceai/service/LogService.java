package com.ai.loganalyzer.traceai.service;

import com.ai.loganalyzer.traceai.entity.LogFile;
import com.ai.loganalyzer.traceai.repository.LogFileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;

@Service
public class LogService {
    private final LogFileRepository logFileRepository;

    public LogService(LogFileRepository logFileRepository) {
        this.logFileRepository = logFileRepository;
    }

    public  Long uploadLog(MultipartFile file) {
        try {
            String path = "logs/" + file.getOriginalFilename();
            Files.copy(file.getInputStream(), Paths.get(path));

            LogFile log = new LogFile();
            log.setFileName(file.getOriginalFilename());
            log.setFilePath(path);
            log.setUploadTime(LocalDateTime.now());

            logFileRepository.save(log);


            return log.getId();

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("File upload failed");
        }
    }
}
