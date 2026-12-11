package com.example.transaction_in_springboot.repoository;

import com.example.transaction_in_springboot.entity.TransferAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferAccountRepository extends JpaRepository<TransferAccount,Long> {
}
