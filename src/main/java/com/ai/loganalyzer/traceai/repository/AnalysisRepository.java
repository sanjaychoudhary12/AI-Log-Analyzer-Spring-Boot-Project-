package com.ai.loganalyzer.traceai.repository;

import com.ai.loganalyzer.traceai.entity.Analysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AnalysisRepository extends JpaRepository<Analysis, Long> {

    Optional<Analysis> findByLogId(Long logId);
}