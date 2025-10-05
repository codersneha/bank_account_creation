package com.example.Bank_Account_Creation.service.account;

import com.example.Bank_Account_Creation.config.FDConfig;
import com.example.Bank_Account_Creation.dto.CreateAccountRequestDto;
import com.example.Bank_Account_Creation.model.*;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Data
@Component
public class AccountServiceFactory {

    @Value("${bank.accounts.savings.interest-rate}")
    private double savingsInterestRate;
    @Value("${bank.accounts.savings.min_balance}")
    private double minBalance;
    @Value("${bank.accounts.current.overdraft-limit}")
    private double currentOverdraftLimit;


    //use FDCalcualtor instead
    private final FDConfig fdConfig;
    private static int id = 1;

    public Account createAccount(CreateAccountRequestDto createAccountRequestDto) {
        return switch (createAccountRequestDto.getAccountType()) {
            case SAVINGS -> SavingsAccount.builder()
                    .id(id++)
                    .accountNo(UUID.randomUUID().toString())
                    .customerId(createAccountRequestDto.getCustomerId())
                    .balance(createAccountRequestDto.getBalance())
                    .savingsInterest(savingsInterestRate)
                    .minimumBalance(minBalance)
                    .build();

            case CURRENT -> CurrentAccount.builder()
                    .id(id++)
                    .accountNo(UUID.randomUUID().toString())
                    .customerId(createAccountRequestDto.getCustomerId())
                    .balance(createAccountRequestDto.getBalance())
                    .currentOverdraft(currentOverdraftLimit)
                    .build();
            case FIXED_DEPOSIT -> FixedDepositAccount.builder()
                        .id(id++)
                        .accountNo(UUID.randomUUID().toString())
                        .customerId(createAccountRequestDto.getCustomerId())
                        .balance(createAccountRequestDto.getBalance())
                        .tenure(createAccountRequestDto.getTenure())
                        .fixedInterest(fdConfig.getInterestRate(createAccountRequestDto.getTenure()))
                        .build();


        };
    }

}
