package com.example.Bank_Account_Creation.model;
import com.example.Bank_Account_Creation.config.FDConfig;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString
public class FixedDepositAccount extends Account{

    private double fixedInterest;
    private final int tenure;
    private boolean matured;
    private final LocalDate creationDate;
    private final SavingsAccount linkedAccount;
    //private final FDConfig fdConfig;
    //creation Date

    @Builder
    public FixedDepositAccount(double fixedInterest, final int tenure, int id, String accountNo, String customerId, double balance, LocalDate creationDate, final SavingsAccount linkedAccount){
        super(id, accountNo, customerId, balance);
        this.fixedInterest= fixedInterest;
        this.tenure=tenure;
        this.creationDate = creationDate;
        this.matured=false;
        this.linkedAccount = linkedAccount;

        //when FD would be creating debit from saving account
    }

    @Override
    public void deposit(double amount) {
        throw new IllegalArgumentException("Operation not supported");
    }

    @Override
    public void withdraw(double amount) {
        if(!matured){
            prematureWithdraw();
        } else {
            maturedWithdraw();
        }
        if(amount >getBalance()){
            throw new RuntimeException("Amount is bigger than ur Balance!");
        }
        balance = 0;
    }

    private boolean checkMaturity(){
        LocalDate todayDate= LocalDate.now();
        int yearDiff = creationDate.getYear() - todayDate.getYear();
        int monthDiff = creationDate.getMonthValue() - todayDate.getMonthValue();

        int totalMonths = yearDiff * 12 + monthDiff;

        return totalMonths >= tenure;
    }

    private void prematureWithdraw(){
        double interest = calculateInterest();
        double amt = getBalance()+interest;
        setBalance(amt);
        //credit to linked account

    }

    private void maturedWithdraw(){
        double interest = calculateInterest();
        double amt = getBalance()+interest;
        setBalance(amt);
        //credit to linked account
    }

    @Override
    public double calculateInterest() {
        LocalDate todayDate= LocalDate.now();
        int yearDiff = creationDate.getYear() - todayDate.getYear();
        int monthDiff = creationDate.getMonthValue() - todayDate.getMonthValue();

        int totalMonths = yearDiff * 12 + monthDiff;
        boolean maturity = checkMaturity();
        double rate;
        if (maturity) {
            rate = fixedInterest;
        } else {
            rate =findRate(totalMonths);
        }
        return balance * (rate/100) *(totalMonths/12.0);
    }

    private double findRate(int months){
        if (months<= 0)return 0.0;
        if (months <=6)return 4.0;
        if (months <= 12)return 4.5;
        if (months<=24)return 5.5;
        return 6.0;
    }
}

/*LocalDate date= LocalDate.now();*/

/*

- FD should be linked with a Saving account
- FD create then debit from the saving account
- FB mature then withdraw to saving account
- FD withdraw -> what's the current tenure, when the withdrawal is getting triggered? just check LocalDate
- calculate the interest rate based on new tenure and deposit to saving account deposite + interest



 */
