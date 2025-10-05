package com.example.Bank_Account_Creation.service.account;

import com.example.Bank_Account_Creation.dto.CreateAccountRequestDto;
import com.example.Bank_Account_Creation.exception.AccountNotFoundException;
import com.example.Bank_Account_Creation.model.Account;

import java.util.List;

public interface IAccountService {
    Account createAccount(CreateAccountRequestDto createAccountRequestDto);
    Account getAccountDetails(int id) throws AccountNotFoundException;
    List<Account> getAllAccountsByCustomer(String customerId);
    Account deposit(int id, double amount) throws AccountNotFoundException;
    Account withdraw(int id, double amount) throws AccountNotFoundException;
    double calculateInterest(int id) throws AccountNotFoundException;
}
