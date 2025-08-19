package com.example.BankPro.mapper;

import com.example.BankPro.dto.CustomerRequestDto;
import com.example.BankPro.dto.CustomerResponseDto;
import com.example.BankPro.entity.Customer;
import java.util.stream.Collectors;

public class CustomerMapper {
    
    public static Customer toEntity(CustomerRequestDto customerReq){
        if(customerReq == null){
            return null;
        }
        Customer customer = new Customer();
        customer.setName(customerReq.getName());
        customer.setEmail(customerReq.getEmail());
        customer.setPhone(customerReq.getPhone());
        return customer;
    }

    public static CustomerResponseDto toResponseDto(Customer customer){
        if(customer == null){
            return null;
        }
        return new CustomerResponseDto(
            customer.getId(),
            customer.getName(),
            customer.getEmail(),
            customer.getPhone(),
            customer.getAccounts() != null ? customer.getAccounts().size() : 0
        );
    }
}
