package com.aviral.expense_tracker.controller;

import com.aviral.expense_tracker.model.Expense;
import com.aviral.expense_tracker.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExpenseService expenseService;

    @Test
    void testAddExpense() throws Exception {

        Expense expense = new Expense(
                1L,
                "Pizza",
                500.0,
                "Food",
                LocalDate.parse("2026-07-31")
        );

        when(expenseService.addExpense(any())).thenReturn(expense);

        mockMvc.perform(post("/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title":"Pizza",
                                  "amount":500,
                                  "category":"Food",
                                  "date":"2026-07-31"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Pizza"))
                .andExpect(jsonPath("$.amount").value(500));
    }

    @Test
    void testGetAllExpenses() throws Exception {

        Expense expense = new Expense(
                1L,
                "Pizza",
                500.0,
                "Food",
                LocalDate.parse("2026-07-31")
        );

        when(expenseService.getAllExpenses())
                .thenReturn(List.of(expense));

        mockMvc.perform(get("/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Pizza"));
    }

    @Test
    void testFilterByCategory() throws Exception {

        Expense expense = new Expense(
                1L,
                "Burger",
                300.0,
                "Food",
                LocalDate.parse("2026-07-31")
        );

        when(expenseService.getExpensesByCategory("Food"))
                .thenReturn(List.of(expense));

        mockMvc.perform(get("/expenses?category=Food"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].category").value("Food"));
    }

    @Test
    void testGetTotalExpenses() throws Exception {

        when(expenseService.getTotalExpenses())
                .thenReturn(800.0);

        mockMvc.perform(get("/expenses/total"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(800));
    }

    @Test
    void testDeleteExpense() throws Exception {

        doReturn(true)
                .when(expenseService)
                .deleteExpense(1L);

        mockMvc.perform(delete("/expenses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("Expense deleted successfully"));
    }

    @Test
    void testValidationFailure() throws Exception {

        mockMvc.perform(post("/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                   "title":"",
                                   "amount":-10,
                                   "category":"",
                                   "date":null
                                }
                                """))
                .andExpect(status().isBadRequest());
    }
}