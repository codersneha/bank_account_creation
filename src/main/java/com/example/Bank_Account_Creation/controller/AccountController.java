package com.example.Bank_Account_Creation.controller;

import com.example.Bank_Account_Creation.dto.CreateAccountRequestDto;
import com.example.Bank_Account_Creation.dto.TransactionRequestDto;
import com.example.Bank_Account_Creation.exception.AccountNotFoundException;
import com.example.Bank_Account_Creation.model.Account;
import com.example.Bank_Account_Creation.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<String> createAccount(@RequestBody CreateAccountRequestDto createAccountRequestDto){
        final Account account = accountService.createAccount(createAccountRequestDto);
        return ResponseEntity.ok("Successfully added Account " + account.toString());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(@PathVariable int id) throws AccountNotFoundException, javax.security.auth.login.AccountNotFoundException {
        return ResponseEntity.ok(accountService.getAccountDetails(id));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Account>> getAllAccountsByCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(accountService.getAllAccountsByCustomer(customerId));
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable("id")int id, @RequestBody TransactionRequestDto transactionRequestDto) throws AccountNotFoundException{
        return ResponseEntity.ok(accountService.deposit(id, transactionRequestDto.getAmount()));

    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable("id")int id, @RequestBody TransactionRequestDto transactionRequestDto) throws AccountNotFoundException{
        return ResponseEntity.ok(accountService.withdraw(id, transactionRequestDto.getAmount()));

    }

    @GetMapping("/{id}/interest")
    public ResponseEntity<Double> calculateInterest(@PathVariable int id, @RequestParam double amount) throws AccountNotFoundException{
        return ResponseEntity.ok(accountService.calculateInterest(id));
    }

}
