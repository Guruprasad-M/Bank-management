package com.obs.bank.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.obs.bank.repository.*;
import com.obs.bank.entity.*;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;
    


    public AccountService(AccountRepository accountRepo, TransactionRepository transactionRepo) 
    {
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    @Transactional
    public Transaction deposit(Long customerId, Double amount) 
    {
        if (amount == null || amount <= 0) 
        	throw new IllegalArgumentException("Amount must be > 0");
        
        Account acct = accountRepo.findById(customerId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        acct.setBalance(acct.getBalance() + amount);
        accountRepo.save(acct);
        
        Transaction t = new Transaction();
        t.setAccount(acct); 
        t.setAmount(amount); 
        t.setTransactionType("DEPOSIT");
        return transactionRepo.save(t);
    }

    @Transactional
    public Transaction withdraw(Long accountId, Double amount) 
    {
        if (amount == null || amount <= 0) 
        	throw new IllegalArgumentException("Amount must be > 0");
        
        Account acct = accountRepo.findById(accountId).orElseThrow(() -> new IllegalArgumentException("Account not found"));
        
        if (acct.getBalance() < amount) 
        	throw new IllegalStateException("Insufficient funds");
        
        acct.setBalance(acct.getBalance() - amount);
        accountRepo.save(acct);
        
        Transaction t = new Transaction();
        t.setAccount(acct); 
        t.setAmount(amount); 
        t.setTransactionType("WITHDRAW");
        return transactionRepo.save(t);
    }

    public List<Transaction> getHistory(Long accountId) 
    {
        Account acct = accountRepo.findById(accountId).orElseThrow();
        return transactionRepo.findByAccountOrderByTransactionDateDesc(acct);
    }

    
    @Transactional
    public String transferByAccount(Account fromAccount, Account toAccount, Double amount, String remarks) {

        if (amount == null || amount <= 0) 
            return ("Amount must be greater than 0");

        
        boolean isFromAccount = fromAccount.getAccountNumber()!= null;

        boolean isToAccount = toAccount.getAccountNumber() != null ;

        if (isFromAccount) {
            if (fromAccount.getBalance() < amount || fromAccount.getBalance() <= 1000 || fromAccount.getBalance() - amount < 1000)
            	return "Insufficient balance in sender’s account.";
 
            fromAccount.setBalance(fromAccount.getBalance() - amount);
        }

        if (isToAccount) {
        	toAccount.setBalance(toAccount.getBalance() + amount);
        }

        Transaction debitTx = new Transaction();
        debitTx.setAccount(fromAccount);
        debitTx.setAmount(amount);
        debitTx.setTransactionType("Withdraw");
        transactionRepo.save(debitTx);

        Transaction creditTx = new Transaction();
        creditTx.setAccount(toAccount);
        creditTx.setAmount(amount);
        creditTx.setTransactionType("Deposit");
        transactionRepo.save(creditTx);

        return "Transaction Successful";
    }

    @Transactional
    public String transferByCreditCard(Account fromAccount, String cvv, String expiry, Account toAccount, Double amount, String remarks) {

        

        if (fromAccount.getCreditCardNumber() != null) {
            
            
            boolean valid =(fromAccount.getCreditCardNumber() != null && cvv.equals(fromAccount.getCreditCvv()) && expiry.equals(fromAccount.getCreditExpiryDate()));

            if (!valid)
               return "Sender CVV or expiry date is invalid.";
        }

        boolean isToAccount = toAccount.getAccountNumber() != null ;

        if (amount == null || amount <= 0) 
            return "Amount must be greater than 0";
       
        if (isToAccount) {
        	toAccount.setBalance(toAccount.getBalance() + amount);
        }

        
        Transaction debitTx = new Transaction();
        debitTx.setAccount(fromAccount);
        debitTx.setAmount(amount);
        debitTx.setTransactionType("Credit Card");
        transactionRepo.save(debitTx);

        Transaction creditTx = new Transaction();
        creditTx.setAccount(toAccount);
        creditTx.setAmount(amount);
        creditTx.setTransactionType("Deposit");
        transactionRepo.save(creditTx);

        return "Transaction Successful";
    }

    @Transactional
    public String transferByDebitCard(Account fromAccount, String cvv, String expiry, Account toAccount, Double amount, String remarks) {

        

        if (fromAccount.getDebitCardNumber() != null) {
            if (cvv == null || expiry == null)
                return "Sender must provide CVV and expiry date.";
            
            boolean valid =(fromAccount.getDebitCardNumber() != null && cvv.equals(fromAccount.getDebitCvv()) && expiry.equals(fromAccount.getDebitExpiryDate()));

            if (!valid)
               return "Sender CVV or expiry date is invalid.";
        }
        
        boolean isFromAccount = fromAccount.getAccountNumber()!= null;
        boolean isToAccount = toAccount.getAccountNumber() != null ;

        if (amount == null || amount <= 0) 
            return "Amount must be greater than 0";

        if (isFromAccount) {
            if (fromAccount.getBalance() < amount || fromAccount.getBalance() <= 1000 || fromAccount.getBalance() - amount < 1000)
            	return "Insufficient balance in sender’s account.";
 
            fromAccount.setBalance(fromAccount.getBalance() - amount);
        }
        
        if (isToAccount) {
        	toAccount.setBalance(toAccount.getBalance() + amount);
        }

        
        Transaction debitTx = new Transaction();
        debitTx.setAccount(fromAccount);
        debitTx.setAmount(amount);
        debitTx.setTransactionType("Withdraw");
        transactionRepo.save(debitTx);

        Transaction creditTx = new Transaction();
        creditTx.setAccount(toAccount);
        creditTx.setAmount(amount);
        creditTx.setTransactionType("Deposit");
        transactionRepo.save(creditTx);

        return "Transaction Successful";
    }
}
