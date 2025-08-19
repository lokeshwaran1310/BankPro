package com.example.BankPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BankPro.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
}
