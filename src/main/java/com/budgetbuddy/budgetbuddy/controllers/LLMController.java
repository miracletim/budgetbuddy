package com.budgetbuddy.budgetbuddy.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/llm")
public class LLMController {
	
	@GetMapping("/test")
	public String testLLM() {
		return "LLM route working! 🔥";
	}

}
