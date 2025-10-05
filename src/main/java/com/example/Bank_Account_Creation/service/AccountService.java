package com.example.Bank_Account_Creation.service;

import com.example.Bank_Account_Creation.dto.CreateAccountRequestDto;
import com.example.Bank_Account_Creation.exception.AccountNotFoundException;
import com.example.Bank_Account_Creation.model.Account;
import com.example.Bank_Account_Creation.repository.IAccountRepository;
import com.example.Bank_Account_Creation.service.account.AccountServiceFactory;
import com.example.Bank_Account_Creation.service.account.IAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {
    private final IAccountRepository accountRepository;
    private final AccountServiceFactory accountServiceFactory;

    @Override
    public Account createAccount(CreateAccountRequestDto createAccountRequestDto) {
        Account account = accountServiceFactory.createAccount(createAccountRequestDto);
        accountRepository.save(account);
        return account;
    }
    @Override
    public Account getAccountDetails(int id) throws AccountNotFoundException {
        return accountRepository.get(id);
    }
    @Override
    public List<Account> getAllAccountsByCustomer(String customerId) {
        return accountRepository.getCustomer(customerId);
    }
    @Override
    public Account deposit(int id, double amount) throws AccountNotFoundException {
        Account account = accountRepository.get(id);
        account.deposit(amount);
        return account;
    }
    @Override
    public Account withdraw(int id, double amount) throws AccountNotFoundException {
        Account account = accountRepository.get(id);
        account.withdraw(amount);
        return account;
    }
    @Override
    public double calculateInterest(int id) throws AccountNotFoundException {
        Account account = accountRepository.get(id);
        return account.calculateInterest();
    }

}

