package com.example.BankPro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.BankPro.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
    Customer findByName(String name);
}
