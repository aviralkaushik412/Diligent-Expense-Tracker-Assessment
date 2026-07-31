package com.aviral.expense_tracker.controller;

import com.aviral.expense_tracker.model.Expense;
import com.aviral.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.aviral.expense_tracker.dto.MessageResponse;
import com.aviral.expense_tracker.dto.TotalResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@Tag(
        name = "Expense API",
        description = "REST API for managing personal expenses"
)
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @Operation(
            summary = "Add a new expense",
            description = "Creates and stores a new expense in memory."
    )
    @PostMapping
    public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense) {
        Expense savedExpense = expenseService.addExpense(expense);
        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get all expenses",
            description = "Returns all expenses or filters them by category if the category query parameter is provided."
    )
    @GetMapping
    public ResponseEntity<List<Expense>> getExpenses(
            @RequestParam(required = false) String category) {

        if (category != null) {
            return ResponseEntity.ok(expenseService.getExpensesByCategory(category));
        }

        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @Operation(
            summary = "Calculate total expenses",
            description = "Returns the total amount of all expenses or only the specified category."
    )
    @GetMapping("/total")
    public ResponseEntity<TotalResponse> getTotalExpenses(
            @RequestParam(required = false) String category) {

        if (category != null) {
            double total = expenseService.getTotalExpensesByCategory(category);
            return ResponseEntity.ok(new TotalResponse(category, total));
        }

        double total = expenseService.getTotalExpenses();
        return ResponseEntity.ok(new TotalResponse(total));
    }

    @Operation(
            summary = "Delete an expense",
            description = "Deletes an expense using its unique ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteExpense(@PathVariable Long id) {

        boolean deleted = expenseService.deleteExpense(id);

        if (deleted) {
            return ResponseEntity.ok(
                    new MessageResponse("Expense deleted successfully")
            );
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new MessageResponse("Expense not found"));
    }
}