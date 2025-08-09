package com.budgetbuddy.budgetbuddy.controllers;

import com.budgetbuddy.budgetbuddy.dtos.BudgetPlanRequest;
import com.budgetbuddy.budgetbuddy.dtos.BudgetPlanResponse;
import com.budgetbuddy.budgetbuddy.services.BudgetPlanService;
import com.budgetbuddy.budgetbuddy.services.GeminiService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {
	
	@Autowired
	private GeminiService geminiService;
	
	@Autowired
	private BudgetPlanService budgetPlanService;  // inject BudgetPlanService
	
	@PostMapping("/generate")
	public ResponseEntity<?> generateResponse(@RequestBody BudgetPlanRequest request) {
		String prompt = request.getPrompt();
		if(prompt == null || prompt.trim().isEmpty()) {
			return ResponseEntity.badRequest().body("Prompt must not be empty");
		}
		
		String systemStaticPrompt = "You are a shopping assistant."
				+ "From the user's message, extract their budget and a weighted list of relevant items based on the event or activity they describe."
				+ "Output the result as JSON object with keys: budget, intent, and items(each with name and weight)."
				+ "Return JSON object only. DO NOT WRAP IT WITH MARKDOWN TO SHOW IT IS JSON.";
		
		String finalPrompt = systemStaticPrompt + " " + prompt;
		
		// Step 1: Ask Gemini for the JSON string
		String jsonResult = geminiService.askGemini(finalPrompt);
		
		try {
			// Step 2: Parse JSON string into DTO
			BudgetPlanResponse parsedResponse = budgetPlanService.parseGeminiResponse(jsonResult);
			
			// Optional Step 3: Save parsed DTO as entity
			budgetPlanService.saveBudgetPlan(parsedResponse);
			
			// Step 4: Return parsed DTO to client
			return ResponseEntity.ok(parsedResponse);
			
		} catch (Exception e) {
			return ResponseEntity
				.status(500)
				.body("Failed to parse Gemini response: " + e.getMessage());
		}
	}
}

