package com.budgetbuddy.budgetbuddy.controllers;

import com.budgetbuddy.budgetbuddy.dtos.BudgetPlanResponse;
import com.budgetbuddy.budgetbuddy.entities.BudgetPlan;
import com.budgetbuddy.budgetbuddy.services.BudgetPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/budget-plans")
public class BudgetPlanController {

    @Autowired
    private BudgetPlanService budgetPlanService;

    // POST endpoint to save BudgetPlanResponse DTO and persist it
    @PostMapping
    public ResponseEntity<BudgetPlan> createBudgetPlan(@RequestBody BudgetPlanResponse budgetPlanResponse) {
        BudgetPlan savedPlan = budgetPlanService.saveBudgetPlan(budgetPlanResponse);
        return ResponseEntity.ok(savedPlan);
    }

    // GET endpoint to retrieve BudgetPlan by ID
    @GetMapping("/{id}")
    public ResponseEntity<BudgetPlan> getBudgetPlan(@PathVariable Long id) {
        BudgetPlan plan = budgetPlanService.getBudgetPlan(id);
        if (plan == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plan);
    }
}
