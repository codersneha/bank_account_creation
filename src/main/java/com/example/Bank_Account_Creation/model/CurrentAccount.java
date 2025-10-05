package com.example.Bank_Account_Creation.model;


import lombok.*;
import org.springframework.beans.factory.annotation.Value;


@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = true)
public class CurrentAccount extends Account{

    private final double currentOverdraft;

    @Builder
    public CurrentAccount(final double currentOverdraft, int id, String accountNo, String customerId, double balance) {
        super(id, accountNo, customerId, balance);
        this.currentOverdraft = currentOverdraft;
    }

    @Override
    public void withdraw(double amount) {
        if(amount > currentOverdraft + balance) {
            throw new RuntimeException("Overdraft limit is exceeded!");
        }
        setBalance(balance-amount);
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }
}
