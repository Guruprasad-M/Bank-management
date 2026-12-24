package com.obs.bank.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.obs.bank.entity.Account;
import com.obs.bank.entity.Customer;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
    Optional<Account> findByDebitCardNumber(String debitCardNumber);
    Optional<Account> findByCreditCardNumber(String creditCardNumber);
    Optional<Account> findByDebitCvv(String debitCvv);
    Optional<Account> findByCreditCvv(String creditCvv);
    Optional<Account> findByDebitExpiryDate(String debitExpiryDate);
    Optional<Account> findByCreditExpiryDate(String creditExpiryDate);
	
}

