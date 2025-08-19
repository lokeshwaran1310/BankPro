package com.example.BankPro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BankPro.dto.AccountRequestDto;
import com.example.BankPro.dto.AccountResponseDto;
import com.example.BankPro.entity.Account;
import com.example.BankPro.entity.Customer;
import com.example.BankPro.exceptions.EntityNotFoundException;
import com.example.BankPro.exceptions.InsufficientBalanceException;
import com.example.BankPro.mapper.AccountMapper;
import com.example.BankPro.repository.AccountRepository;
import com.example.BankPro.repository.CustomerRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Autowired
    private CustomerRepository customerRepository;

    public AccountResponseDto createAccount(AccountRequestDto accountRequest) {
        if(accountRequest.getBalance() < 0) {
            throw new InsufficientBalanceException("Account balance cannot be negative");
        }
        Account account = AccountMapper.toEntity(accountRequest);
        Customer customer = customerRepository.findById(accountRequest.getCustomerId())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + accountRequest.getCustomerId()));
        account.setCustomer(customer);
        accountRepository.save(account);
        return AccountMapper.toResponseDto(account);
    }

    public AccountResponseDto getAccountById(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));
        return AccountMapper.toResponseDto(account);
    }

    public AccountResponseDto updateAccount(Long id, AccountRequestDto accountRequest) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));
        account.setAccountNumber(accountRequest.getAccountNumber());
        account.setAccountType(accountRequest.getAccountType());
        account.setBalance(accountRequest.getBalance());
        accountRepository.save(account);
        return AccountMapper.toResponseDto(account);
    }

    public void deleteAccount(Long id) {
        if(!accountRepository.existsById(id)) {
            throw new EntityNotFoundException("Account not found with id: " + id);
        }
        accountRepository.deleteById(id);
    }

    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(AccountMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
