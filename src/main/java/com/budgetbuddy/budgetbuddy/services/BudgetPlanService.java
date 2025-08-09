package com.budgetbuddy.budgetbuddy.services;

import com.budgetbuddy.budgetbuddy.dtos.BudgetPlanResponse;
import com.budgetbuddy.budgetbuddy.entities.BudgetItem;
import com.budgetbuddy.budgetbuddy.entities.BudgetPlan;
import com.budgetbuddy.budgetbuddy.repositories.BudgetPlanRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BudgetPlanService {

    @Autowired
    private BudgetPlanRepository budgetPlanRepository;

    // Save DTO as entity
    public BudgetPlan saveBudgetPlan(BudgetPlanResponse dto) {
        BudgetPlan entity = new BudgetPlan();
        entity.setPrompt(dto.getPrompt());
        entity.setBudgetCeiling(dto.getBudgetCeiling());

        List<BudgetItem> items = dto.getBudgetItems().stream().map(dtoItem -> {
            BudgetItem item = new BudgetItem();
            item.setName(dtoItem.getName());
            item.setRelevanceScore(dtoItem.getRelevanceScore());
            return item;
        }).collect(Collectors.toList());

        entity.setBudgetItems(items);

        return budgetPlanRepository.save(entity);
    }

    // Retrieve a BudgetPlan by ID
    public BudgetPlan getBudgetPlan(Long id) {
        return budgetPlanRepository.findById(id).orElse(null);
    }

    // NEW: Parse Gemini JSON response into BudgetPlanResponse DTO
    public BudgetPlanResponse parseGeminiResponse(String jsonString) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(jsonString);

        BudgetPlanResponse response = new BudgetPlanResponse();

        // Parse budget string like "200,000 UGX"
        JsonNode budgetNode = root.get("budget");
        if (budgetNode != null && budgetNode.isTextual()) {
            String budgetStr = budgetNode.asText();
            // Remove commas and non-digit characters
            String digitsOnly = budgetStr.replaceAll("[^\\d]", "");
            if (!digitsOnly.isEmpty()) {
                response.setBudgetCeiling(Double.parseDouble(digitsOnly));
            }
        }

        // Intent → prompt
        JsonNode intentNode = root.get("intent");
        if (intentNode != null && intentNode.isTextual()) {
            response.setPrompt(intentNode.asText());
        }

        // Items array
        JsonNode itemsNode = root.get("items");
        List<BudgetPlanResponse.BudgetItem> budgetItems = new ArrayList<>();
        if (itemsNode != null && itemsNode.isArray()) {
            for (JsonNode itemNode : itemsNode) {
                BudgetPlanResponse.BudgetItem item = new BudgetPlanResponse.BudgetItem();
                JsonNode nameNode = itemNode.get("name");
                if (nameNode != null && nameNode.isTextual()) {
                    item.setName(nameNode.asText());
                }
                JsonNode weightNode = itemNode.get("weight");
                if (weightNode != null && weightNode.isNumber()) {
                    item.setRelevanceScore(weightNode.asDouble());
                }
                budgetItems.add(item);
            }
        }
        response.setBudgetItems(budgetItems);

        return response;
    }
}
