package com.example.BankPro;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.BankPro.entity.Account;
import com.example.BankPro.entity.Customer;
import com.example.BankPro.entity.Transaction;
import com.example.BankPro.repository.AccountRepository;
import com.example.BankPro.repository.CustomerRepository;
import com.example.BankPro.repository.TransactionRepository;

@SpringBootApplication
public class BankProApplication {
    
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private TransactionRepository transactionRepository;
    
	public static void main(String[] args) {
		SpringApplication.run(BankProApplication.class, args);
	}
    
	@Bean
	public CommandLineRunner commandLineRunner(){
      return args->{
		Customer customer1 = new Customer();
		customer1.setName("John Doe");
		customer1.setEmail("john@example.com");
		customer1.setPhone("1234567890");
		customerRepository.save(customer1);
		
		Customer customer2 = new Customer();
		customer2.setName("Jane Smith");
		customer2.setEmail("jane@example.com");
		customer2.setPhone("0987654321");
		customerRepository.save(customer2);

		Account account1 = new Account();
		account1.setAccountNumber("ACC001");
		account1.setAccountType("Savings");
		account1.setBalance(5000.0);
		account1.setCustomer(customer1);
		accountRepository.save(account1);
		
		Account account2 = new Account();
		account2.setAccountNumber("ACC002");
		account2.setAccountType("Current");
		account2.setBalance(10000.0);
		account2.setCustomer(customer2);
		accountRepository.save(account2);
		
		Transaction transaction1 = new Transaction();
		transaction1.setTransactionDate(LocalDate.now().minusDays(5));
		transaction1.setAmount(1000.0);
		transaction1.setTransactionType("Credit");
		transaction1.setAccount(account1);
		transactionRepository.save(transaction1);
		
		Transaction transaction2 = new Transaction();
		transaction2.setTransactionDate(LocalDate.now().minusDays(3));
		transaction2.setAmount(500.0);
		transaction2.setTransactionType("Debit");
		transaction2.setAccount(account1);
		transactionRepository.save(transaction2);
		
		Transaction transaction3 = new Transaction();
		transaction3.setTransactionDate(LocalDate.now().minusDays(1));
		transaction3.setAmount(2000.0);
		transaction3.setTransactionType("Credit");
		transaction3.setAccount(account2);
		transactionRepository.save(transaction3);
	  };
	}
}
