package com.example.BankPro.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.BankPro.dto.TransactionRequestDto;
import com.example.BankPro.dto.TransactionResponseDto;
import com.example.BankPro.entity.Account;
import com.example.BankPro.entity.Transaction;
import com.example.BankPro.exceptions.EntityNotFoundException;
import com.example.BankPro.exceptions.InsufficientBalanceException;
import com.example.BankPro.mapper.TransactionMapper;
import com.example.BankPro.repository.AccountRepository;
import com.example.BankPro.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public TransactionResponseDto createTransaction(TransactionRequestDto transactionRequest) {
        Transaction transaction = TransactionMapper.toEntity(transactionRequest);
        Account account = accountRepository.findById(transactionRequest.getAccountId())
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + transactionRequest.getAccountId()));
        
        if("Debit".equals(transactionRequest.getTransactionType()) && 
           account.getBalance() < transactionRequest.getAmount()) {
            throw new InsufficientBalanceException("Insufficient balance for debit transaction");
        }
        
        // Update account balance
        if("Credit".equals(transactionRequest.getTransactionType())) {
            account.setBalance(account.getBalance() + transactionRequest.getAmount());
        } else if("Debit".equals(transactionRequest.getTransactionType())) {
            account.setBalance(account.getBalance() - transactionRequest.getAmount());
        }
        
        accountRepository.save(account);
        transaction.setAccount(account);
        transactionRepository.save(transaction);
        return TransactionMapper.toResponseDto(transaction);
    }

    public TransactionResponseDto getTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found with id: " + id));
        return TransactionMapper.toResponseDto(transaction);
    }

    @Transactional
    public TransactionResponseDto updateTransaction(Long id, TransactionRequestDto transactionRequest) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found with id: " + id));
        
        Account account = transaction.getAccount();
        
        if("Credit".equals(transaction.getTransactionType())) {
            account.setBalance(account.getBalance() - transaction.getAmount());
        } else if("Debit".equals(transaction.getTransactionType())) {
            account.setBalance(account.getBalance() + transaction.getAmount());
        }
        
        if("Debit".equals(transactionRequest.getTransactionType()) && 
           account.getBalance() < transactionRequest.getAmount()) {
            throw new InsufficientBalanceException("Insufficient balance for debit transaction");
        }
        
        if("Credit".equals(transactionRequest.getTransactionType())) {
            account.setBalance(account.getBalance() + transactionRequest.getAmount());
        } else if("Debit".equals(transactionRequest.getTransactionType())) {
            account.setBalance(account.getBalance() - transactionRequest.getAmount());
        }
        
        accountRepository.save(account);
        transaction.setTransactionDate(transactionRequest.getTransactionDate());
        transaction.setAmount(transactionRequest.getAmount());
        transaction.setTransactionType(transactionRequest.getTransactionType());
        transactionRepository.save(transaction);
        return TransactionMapper.toResponseDto(transaction);
    }

    @Transactional
    public void deleteTransaction(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found with id: " + id));
        
        Account account = transaction.getAccount();

        if("Credit".equals(transaction.getTransactionType())) {
            account.setBalance(account.getBalance() - transaction.getAmount());
        } else if("Debit".equals(transaction.getTransactionType())) {
            account.setBalance(account.getBalance() + transaction.getAmount());
        }
        
        accountRepository.save(account);
        transactionRepository.deleteById(id);
    }

    public List<TransactionResponseDto> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(TransactionMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public Page<TransactionResponseDto> getTransactionsByAccountAndDateRange(Long accountId, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        if(!accountRepository.existsById(accountId)) {
            throw new EntityNotFoundException("Account not found with id: " + accountId);
        }
        Page<Transaction> transactions = transactionRepository.findByAccountIdAndDateRange(accountId, startDate, endDate, pageable);
        return transactions.map(TransactionMapper::toResponseDto);
    }
}