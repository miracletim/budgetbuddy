package com.budgetbuddy.budgetbuddy.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShoppingController {
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Budget Buddy!";
	}

}
