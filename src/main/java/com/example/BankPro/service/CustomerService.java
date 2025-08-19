package com.example.BankPro.service;

import com.example.BankPro.dto.CustomerRequestDto;
import com.example.BankPro.dto.CustomerResponseDto;
import java.util.List;

public interface CustomerService {
    CustomerResponseDto createCustomer(CustomerRequestDto customer);
    CustomerResponseDto getCustomerById(Long id);
    CustomerResponseDto updateCustomer(Long id, CustomerRequestDto customer);
    void deleteCustomer(Long id);
    CustomerResponseDto getCustomerByName(String name);
    List<CustomerResponseDto> getAllCustomers();
}
