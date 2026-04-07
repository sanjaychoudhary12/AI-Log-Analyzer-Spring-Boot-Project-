package com.ai.loganalyzer.traceai.parser;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

@Component
public class LogParser {

    public List<String> extractImportantLogs(String filePath) {
        List<String> important = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("ERROR") || line.contains("Exception")) {
                    important.add(line);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Parsing failed: " + e.getMessage());
        }

        return important;
    }

}
