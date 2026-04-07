package com.ai.loganalyzer.traceai.ai;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class AiService {

   // private final String API_KEY = ####################
    public String analyzeLogs(List<String> logs) {

//        String prompt = "Analyze logs:\n" + String.join("\n", logs);
//
//        WebClient client = WebClient.create("https://api.openai.com");
//
//        return client.post()
//                .uri("/v1/chat/completions")
//                .header("Authorization", "Bearer " + API_KEY)
//                .bodyValue(Map.of(
//                        "model", "gpt-4o-mini",
//                        "messages", List.of(Map.of("role", "user", "content", prompt))
//                ))
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();

        // 🔥 Mock AI response (temporary)
        return "Summary: Multiple errors detected\n" +
                "Root Cause: NullPointerException due to null object\n" +
                "Suggestion: Add null checks and validate inputs\n" +
                "Severity: HIGH";
    }
   }

