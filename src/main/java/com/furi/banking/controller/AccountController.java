package com.furi.banking.controller;

import com.furi.banking.model.Account;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private List<Account> accounts = new ArrayList<>();

    public AccountController() {
        // Dodanie przykładowych kont
        accounts.add(new Account("12345678", "Jan Kowalski", 1500.50));
        accounts.add(new Account("87654321", "Anna Nowak", 2300.75));
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accounts;
    }

    @GetMapping("/{accountNumber}")
    public Account getAccountByNumber(@PathVariable String accountNumber) {
        return accounts.stream()
                .filter(account -> account.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        accounts.add(account);
        return account;
    }
}
