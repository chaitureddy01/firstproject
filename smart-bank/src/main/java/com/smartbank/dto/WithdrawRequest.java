package com.smartbank.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class WithdrawRequest {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @Min(value = 1, message = "Amount must be greater than zero")
    private Double amount;

    public WithdrawRequest() {
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}