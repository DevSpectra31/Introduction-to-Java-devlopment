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
import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class TransferAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long FromAccountId;

    private Long  toAccountId;

    private BigDecimal amount;

    private LocalDate transferedAt;
    public TransferAccount(long fromTransactionId, long toAccountId, BigDecimal amount, LocalDate transferedAt) {
        this.FromAccountId=fromTransactionId;
        this.toAccountId=toAccountId;
        this.amount=amount;
        this.transferedAt=transferedAt;

    }
}
