package com.example.transaction_in_springboot.repoository;

import com.example.transaction_in_springboot.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository  extends JpaRepository<Account,Long> {
}
