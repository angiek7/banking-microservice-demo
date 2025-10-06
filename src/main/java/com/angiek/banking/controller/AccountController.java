package com.angiek.banking.controller;

import com.angiek.banking.model.Account;
import com.angiek.banking.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountRepository repo;
    public AccountController(AccountRepository repo){ this.repo = repo; }

    @GetMapping
    public List<Account> all(){ return repo.findAll(); }

    @PostMapping
    public Account create(@RequestBody Account a){ return repo.save(a); }
}
