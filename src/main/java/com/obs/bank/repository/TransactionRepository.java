package com.obs.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.obs.bank.entity.Transaction;
import com.obs.bank.entity.Account;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountOrderByTransactionDateDesc(Account account);
}