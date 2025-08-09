package com.budgetbuddy.budgetbuddy.dtos;

import java.util.List;

public class BudgetPlanResponse {
	private String prompt;
	private double budgetCeiling;
	private List<BudgetItem> budgetItems;
	
	public static class BudgetItem {
		private String name;
		private double relevanceScore; // Between 0 and 1
		 
		public String getName() {
			return name;
		}
		
		public void setName(String name) {
			this.name = name;
		}
		
		public Double getRelevanceScore() {
			return relevanceScore;
		}
		
		public void setRelevanceScore(Double relevanceScore) {
			this.relevanceScore = relevanceScore;
		}
		
	}
	
	public String getPrompt() {
		return prompt;
	}
	
	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}
	
	public Double getBudgetCeiling() {
		return budgetCeiling;
	}
	
	public void setBudgetCeiling(Double budgetCeiling) {
		this.budgetCeiling = budgetCeiling;
	}
	
	public List<BudgetItem>getBudgetItems() {
		return budgetItems;
	}
	
	public void setBudgetItems(List<BudgetItem> budgetItems) {
		this.budgetItems = budgetItems;
	}

}
