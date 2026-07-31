package com.aviral.expense_tracker.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
@Schema(
        name = "Expense",
        description = "Represents a single expense entry."
)
public class Expense {

    @Schema(description = "Unique identifier of the expense", example = "1")
    private Long id;

    @NotBlank(message = "Title cannot be empty")
    @Schema(description = "Title of the expense", example = "Pizza")
    private String title;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than 0")
    @Schema(description = "Amount spent", example = "500")
    private Double amount;

    @NotBlank(message = "Category cannot be empty")
    @Schema(description = "Expense category", example = "Food")
    private String category;

    @NotNull(message = "Date is required")
    @Schema(description = "Date of the expense", example = "2026-07-31")
    private LocalDate date;

    public Expense() {
    }

    public Expense(Long id, String title, Double amount, String category, LocalDate date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}