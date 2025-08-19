package com.example.BankPro.mapper;

import com.example.BankPro.dto.AccountRequestDto;
import com.example.BankPro.dto.AccountResponseDto;
import com.example.BankPro.entity.Account;


public class AccountMapper {
    
    public static Account toEntity(AccountRequestDto accountReq){
        if(accountReq == null){
            return null;
        }
        Account account = new Account();
        account.setAccountNumber(accountReq.getAccountNumber());
        account.setAccountType(accountReq.getAccountType());
        account.setBalance(accountReq.getBalance());
        return account;
    }

    public static AccountResponseDto toResponseDto(Account account){
        if(account == null){
            return null;
        }
        return new AccountResponseDto(
            account.getId(),
            account.getAccountNumber(),
            account.getAccountType(),
            account.getBalance(),
            account.getCustomer() != null ? account.getCustomer().getId() : null,
            account.getTransactions() != null ? account.getTransactions().size() : 0
        );
    }
}