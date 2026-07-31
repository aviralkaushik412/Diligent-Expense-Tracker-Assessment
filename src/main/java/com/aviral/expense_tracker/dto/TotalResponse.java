package com.aviral.expense_tracker.dto;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TotalResponse {

    private Double total;
    private String category;

    public TotalResponse() {
    }

    public TotalResponse(Double total) {
        this.total = total;
    }

    public TotalResponse(String category, Double total) {
        this.category = category;
        this.total = total;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}