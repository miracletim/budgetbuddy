package com.budgetbuddy.budgetbuddy.repositories;

import com.budgetbuddy.budgetbuddy.entities.BudgetPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BudgetPlanRepository extends JpaRepository<BudgetPlan, Long> {
    // You can add custom queries here later if needed
}
