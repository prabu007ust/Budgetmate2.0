package org.example.budgetmate.service;

import lombok.RequiredArgsConstructor;
import org.example.budgetmate.model.RecurringExpense;
import org.example.budgetmate.repository.RecurringExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecurringExpenseService {

    private  RecurringExpenseRepository recurringExpenseRepository;

    public RecurringExpense save(RecurringExpense expense) {
        return recurringExpenseRepository.save(expense);
    }

    public List<RecurringExpense> getAll() {
        return recurringExpenseRepository.findAll();
    }

    public void delete(Long id) {
        recurringExpenseRepository.deleteById(id);
    }
}
