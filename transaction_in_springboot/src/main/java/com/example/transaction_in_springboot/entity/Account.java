package com.example.transaction_in_springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private BigDecimal balance;

    public void DebitAccount(BigDecimal Amount){
        if (Amount == null || Amount.signum()<0){
            throw new IllegalArgumentException("amount must be psotive");
        }
        if(balance.compareTo(Amount) < 0){
            throw new RuntimeException("insufficient balance");
        }

        balance = balance.subtract(Amount);
    }

    public void CreditAccount(BigDecimal amount){
        if (amount == null || amount.signum()<0){
            throw new IllegalArgumentException("amount must be psotive");
        }
        if(balance.compareTo(amount) < 0){
            throw new RuntimeException("insufficient balance");
        }

        balance=balance.add(amount);
    }
}
