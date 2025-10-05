package com.example.Bank_Account_Creation.model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Account {
    protected int id;
    protected final String accountNo;
    protected final String customerId;
    protected double balance;


    public void deposit(double amount) {
        setBalance(getBalance() + amount);
    }

    public abstract void withdraw(double amount);

    public abstract double calculateInterest();
}
