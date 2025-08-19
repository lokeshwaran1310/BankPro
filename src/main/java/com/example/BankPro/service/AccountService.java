package com.example.BankPro.service;

import java.util.List;
import com.example.BankPro.dto.AccountRequestDto;
import com.example.BankPro.dto.AccountResponseDto;

public interface AccountService {
    AccountResponseDto createAccount(AccountRequestDto account);
    AccountResponseDto getAccountById(Long id);
    AccountResponseDto updateAccount(Long id, AccountRequestDto account);
    void deleteAccount(Long id);
    List<AccountResponseDto> getAllAccounts();
}
