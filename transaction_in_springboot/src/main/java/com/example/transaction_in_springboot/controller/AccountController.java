package com.example.transaction_in_springboot.controller;

import com.example.transaction_in_springboot.entity.Account;
import com.example.transaction_in_springboot.repoository.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountRepository accountRepository;
    public AccountController(AccountRepository accountRepository){
        this.accountRepository=accountRepository;
    }
    @PostMapping
    public ResponseEntity<String> CreateAccount(@RequestBody Account account){
        accountRepository.save(account);
        return ResponseEntity.ok("account created successfully");
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<Optional<Account>> GetAccount(@PathVariable long id){
//        return ResponseEntity.ok(accountService.FindAccount(id));
//    }

}
