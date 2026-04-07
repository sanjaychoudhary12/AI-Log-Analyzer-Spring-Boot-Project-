package com.ai.loganalyzer.traceai.repository;

import com.ai.loganalyzer.traceai.entity.LogFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogFileRepository extends JpaRepository<LogFile, Long> {
}