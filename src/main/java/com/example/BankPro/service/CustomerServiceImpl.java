package com.example.BankPro.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BankPro.dto.CustomerRequestDto;
import com.example.BankPro.dto.CustomerResponseDto;
import com.example.BankPro.entity.Customer;
import com.example.BankPro.exceptions.EntityNotFoundException;
import com.example.BankPro.mapper.CustomerMapper;
import com.example.BankPro.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public CustomerResponseDto createCustomer(CustomerRequestDto customer) {
        Customer newCustomer=CustomerMapper.toEntity(customer);
        customerRepository.save(newCustomer);
        return CustomerMapper.toResponseDto(newCustomer);      
    }
    public CustomerResponseDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
        return CustomerMapper.toResponseDto(customer);
    }
    public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto customerRequest){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
        customer.setName(customerRequest.getName());
        customer.setEmail(customerRequest.getEmail());
        customer.setPhone(customerRequest.getPhone());
        customerRepository.save(customer);
        return CustomerMapper.toResponseDto(customer);
    }
    public void deleteCustomer(Long id){
        if(!customerRepository.existsById(id)) {
            throw new EntityNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
    public CustomerResponseDto getCustomerByName(String name){
        Customer customer = customerRepository.findByName(name);
        if(customer == null) {
            throw new EntityNotFoundException("Customer not found with name: " + name);
        }
        return CustomerMapper.toResponseDto(customer);
    }
    
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(CustomerMapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
}
