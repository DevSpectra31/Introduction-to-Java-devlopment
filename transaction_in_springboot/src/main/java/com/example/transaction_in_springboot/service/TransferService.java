package com.example.transaction_in_springboot.service;

import com.example.transaction_in_springboot.entity.Account;
import com.example.transaction_in_springboot.entity.TransferAccount;
import com.example.transaction_in_springboot.repoository.AccountRepository;
import com.example.transaction_in_springboot.repoository.TransferAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class TransferService {
    private AccountRepository accountRepository;
    private TransferAccountRepository transferAccountRepository;
    public TransferService(AccountRepository accountRepository,TransferAccountRepository transferAccountRepository){
        this.accountRepository=accountRepository;
        this.transferAccountRepository=transferAccountRepository;
    }
    @Transactional
    public void TransferRecored(long FromTransactionId,long ToTransactionId,BigDecimal amount) throws Throwable{
        Account accountFrom = accountRepository.findById(FromTransactionId).orElseThrow(()->new RuntimeException("user not found"));
        Account Toaccount =accountRepository.findById(ToTransactionId).orElseThrow(()->new RuntimeException("user not found"));
        accountFrom.DebitAccount(amount);
        accountRepository.saveAndFlush(accountFrom);
        Toaccount.CreditAccount(amount);
        accountRepository.saveAndFlush(Toaccount);
        transferAccountRepository.save(new TransferAccount(
                FromTransactionId,
                ToTransactionId,
                amount,
                LocalDate.now()
        ));
    }
}
