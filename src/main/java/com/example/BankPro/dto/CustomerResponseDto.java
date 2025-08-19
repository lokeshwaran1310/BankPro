package com.example.BankPro.dto;

public class CustomerResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Integer accountCount;

    public CustomerResponseDto() {
        
    }

    public CustomerResponseDto(Long id, String name, String email, String phone, Integer accountCount) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.accountCount = accountCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getAccountCount() {
        return accountCount;
    }

    public void setAccountCount(Integer accountCount) {
        this.accountCount = accountCount;
    }
}