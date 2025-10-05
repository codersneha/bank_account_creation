package com.example.Bank_Account_Creation.repository;

import com.example.Bank_Account_Creation.exception.AccountNotFoundException;
import com.example.Bank_Account_Creation.model.Account;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Repository
public class AccountRepositoryImpl implements IAccountRepository{

    private final List<Account> accountList = new ArrayList<>();

    @Override
    public void save(Account account) {
        accountList.add(account);
    }

    @Override
    public List<Account> getAll() {
        return accountList;
    }

    @Override
    public Account get(int id) throws AccountNotFoundException {
        for (Account account : accountList) {
            if (account.getId() == id) {
                return account;
            }
        }
        throw new AccountNotFoundException("Account with id"+id +"not found");
    }

    @Override
    public List<Account> getCustomer(String customerId) throws AccountNotFoundException {
        for (Account account : accountList) {
            if (account.getCustomerId().equals(customerId)) {
                return accountList;
            }
        }
        throw new AccountNotFoundException("Customer with id"+customerId +"not found");
    }

}
