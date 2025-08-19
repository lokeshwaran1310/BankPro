package com.example.BankPro.service;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.BankPro.dto.TransactionRequestDto;
import com.example.BankPro.dto.TransactionResponseDto;

public interface TransactionService {
    TransactionResponseDto createTransaction(TransactionRequestDto transaction);
    TransactionResponseDto getTransactionById(Long id);
    TransactionResponseDto updateTransaction(Long id, TransactionRequestDto transaction);
    void deleteTransaction(Long id);
    List<TransactionResponseDto> getAllTransactions();
    Page<TransactionResponseDto> getTransactionsByAccountAndDateRange(Long accountId, LocalDate startDate, LocalDate endDate, Pageable pageable);
}