package com.example.BankPro.mapper;

import com.example.BankPro.dto.TransactionRequestDto;
import com.example.BankPro.dto.TransactionResponseDto;
import com.example.BankPro.entity.Transaction;

public class TransactionMapper {
    
    public static Transaction toEntity(TransactionRequestDto transactionReq){
        if(transactionReq == null){
            return null;
        }
        Transaction transaction = new Transaction();
        transaction.setTransactionDate(transactionReq.getTransactionDate());
        transaction.setAmount(transactionReq.getAmount());
        transaction.setTransactionType(transactionReq.getTransactionType());
        return transaction;
    }

    public static TransactionResponseDto toResponseDto(Transaction transaction){
        if(transaction == null){
            return null;
        }
        return new TransactionResponseDto(
            transaction.getId(),
            transaction.getTransactionDate(),
            transaction.getAmount(),
            transaction.getTransactionType(),
            transaction.getAccount() != null ? transaction.getAccount().getId() : null
        );
    }
}