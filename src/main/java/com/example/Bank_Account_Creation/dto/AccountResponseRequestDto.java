package com.example.Bank_Account_Creation.dto;

import com.example.Bank_Account_Creation.model.AccountType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder

public class AccountResponseRequestDto {
    private String accountNo;
    private String customerId;
    private AccountType accountType;
    private double balance;
}
