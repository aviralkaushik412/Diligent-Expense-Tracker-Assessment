package com.aviral.expense_tracker.repository;

import com.aviral.expense_tracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();

    public List<Expense> findAll() {
        return expenses;
    }

    public void save(Expense expense) {
        expenses.add(expense);
    }

    public boolean deleteById(Long id) {
        return expenses.removeIf(expense -> expense.getId().equals(id));
    }
}