package org.example.budgetmate.repository;

import org.example.budgetmate.model.RecurringExpense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecurringExpenseRepository extends JpaRepository<RecurringExpense, Long> {
}
