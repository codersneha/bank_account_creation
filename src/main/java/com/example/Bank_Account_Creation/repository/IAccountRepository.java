package com.example.Bank_Account_Creation.repository;

import com.example.Bank_Account_Creation.model.Account;

import java.util.List;

public interface IAccountRepository {

    void save(Account account);
    List<Account> getAll();
    Account get(int id);

    List<Account> getCustomer(String customerId);
}
