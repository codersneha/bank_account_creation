package com.example.Bank_Account_Creation.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class Customer {
    private final String customerId;
    private String name;
    private String email;
    private String phoneNo;
    private final List<Account> accounts = new ArrayList<>();
}
