package com.example.BankPro.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

public class AccountRequestDto {
    @NotBlank(message = "Account number is required")
    private String accountNumber;
    
    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "^(Savings|Current)$", message = "Account type must be Savings or Current")
    private String accountType;
    
    @NotNull(message = "Balance is required")
    @Positive(message = "Balance must be positive")
    private Double balance;
    
    @NotNull(message = "Customer ID is required")
    private Long customerId;

    public AccountRequestDto() {
        
    }

    public AccountRequestDto(String accountNumber, String accountType, Double balance, Long customerId) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.customerId = customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}