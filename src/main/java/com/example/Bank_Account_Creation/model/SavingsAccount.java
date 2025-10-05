package com.example.Bank_Account_Creation.model;


import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.beans.factory.annotation.Value;


@Data
public class SavingsAccount extends Account {


    private final double savingsInterest;
    private final double minimumBalance;

    @Builder
    public SavingsAccount (final double savingsInterest, final double minimumBalance, int id, String accountNo, String customerId, double balance) {
        super(id, accountNo, customerId, balance);
        this.savingsInterest = savingsInterest;
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < minimumBalance) {
            throw new RuntimeException("Minimum Balance is required!");
        }
        setBalance(balance - amount);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * savingsInterest / 100;
    }



}
