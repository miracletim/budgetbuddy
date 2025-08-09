package com.budgetbuddy.budgetbuddy.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.*;

@Service
public class GeminiService {
	
	@Value("${gemini.api.key}")
	private String apiKey;
	
	private final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=";
	
	public String askGemini(String prompt) {
		RestTemplate restTemplate = new RestTemplate();
		
		// Prepare payload
		Map<String, Object> contentPart = new HashMap<>();
		contentPart.put("text", prompt);
		
		Map<String, Object> innerContent = new HashMap<>();
		innerContent.put("parts", List.of(contentPart));
		
		Map<String, Object> payload = new HashMap<>();
		payload.put("contents", List.of(innerContent));
		
		// Prepare headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);
		
		// Send request
		String url = GEMINI_API_URL + apiKey;
		
		try {
			ResponseEntity<Map> response = restTemplate.postForEntity(
					url,
					entity,
					Map.class
					);
			System.out.println(response.getBody());
			Map<String, Object> body = response.getBody();
			Map<String, Object> candidate = ((List<Map<String, Object>>) body.get("candidates")).get(0);
			Map<String, Object> content = (Map<String, Object>) candidate.get("content");
			List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
			Map<String, Object> firstPart = parts.get(0);
			return (String) firstPart.get("text");
		}catch (Exception e) {
			return "Error parsing Gemini response: " + e.getMessage();
		}
	}

}
