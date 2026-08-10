package com.smartbank.dto;

public class WithdrawResponse {

    private String message;
    private String accountNumber;
    private Double balance;

    public WithdrawResponse() {
    }

    public WithdrawResponse(String message,
                            String accountNumber,
                            Double balance) {
        this.message = message;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}