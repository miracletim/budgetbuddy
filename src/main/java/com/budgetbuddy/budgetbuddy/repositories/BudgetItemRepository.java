package com.budgetbuddy.budgetbuddy.repositories;

import com.budgetbuddy.budgetbuddy.entities.BudgetItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BudgetItemRepository extends JpaRepository<BudgetItem, Long> {
}
