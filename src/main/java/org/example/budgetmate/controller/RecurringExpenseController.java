package org.example.budgetmate.controller;

import org.example.budgetmate.model.RecurringExpense;
import org.example.budgetmate.repository.RecurringExpenseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recurring-expenses")
@CrossOrigin(origins = "http://localhost:5173")
public class RecurringExpenseController {

    private final RecurringExpenseRepository repository;

    public RecurringExpenseController(RecurringExpenseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<RecurringExpense> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public RecurringExpense add(@RequestBody RecurringExpense expense) {
        return repository.save(expense);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
