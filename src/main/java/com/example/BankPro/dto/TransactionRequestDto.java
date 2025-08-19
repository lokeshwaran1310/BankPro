package com.example.BankPro.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

public class TransactionRequestDto {
    @NotNull(message = "Transaction date is required")
    private LocalDate transactionDate;
    
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;
    
    @NotNull(message = "Transaction type is required")
    @Pattern(regexp = "^(Credit|Debit)$", message = "Transaction type must be Credit or Debit")
    private String transactionType;
    
    @NotNull(message = "Account ID is required")
    private Long accountId;

    public TransactionRequestDto() {
        
    }

    public TransactionRequestDto(LocalDate transactionDate, Double amount, String transactionType, Long accountId) {
        this.transactionDate = transactionDate;
        this.amount = amount;
        this.transactionType = transactionType;
        this.accountId = accountId;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }
}