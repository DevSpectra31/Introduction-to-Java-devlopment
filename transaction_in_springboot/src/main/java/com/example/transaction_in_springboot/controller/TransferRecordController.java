package com.example.transaction_in_springboot.controller;

import com.example.transaction_in_springboot.entity.TransferAccount;
import com.example.transaction_in_springboot.service.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transfer")
public class TransferRecordController {
    private TransferService transferService;
    public TransferRecordController(TransferService transferService){
        this.transferService=transferService;
    }
    @PostMapping
    public ResponseEntity<String> Transaction(@RequestBody TransferAccount transferAccount) throws Throwable {
        System.out.println("From id : " + transferAccount.getFromAccountId());
        System.out.println("To id : "+transferAccount.getToAccountId());
        System.out.println("amount : " + transferAccount.getAmount());
        transferService.TransferRecored(transferAccount.getFromAccountId(),transferAccount.getToAccountId(),transferAccount.getAmount());
        return ResponseEntity.ok("Transfer done");
    }
}
