package com.obs.bank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @ManyToOne
    @JoinColumn(name="account_account_id", nullable=false)
    private Account account;

    private String transactionType; 
    private Double amount;
    private LocalDateTime transactionDate = LocalDateTime.now();
    private String remarks;

    public Long getTransactionId() { 
    	return transactionId; 
    }
    public void setTransactionId(Long transactionId) { 
    	this.transactionId = transactionId; 
    }
    
    public Account getAccount() { 
    	return account; 
    }
    public void setAccount(Account account) { 
    	this.account = account; 
    }
    
    public String getTransactionType() { 
    	return transactionType; 
    }
    public void setTransactionType(String transactionType) { 
    	this.transactionType = transactionType; 
    }
    
    public Double getAmount() { 
    	return amount; 
    }
    public void setAmount(Double amount) { 
    	this.amount = amount; 
    }
    
    public LocalDateTime getTransactionDate() { 
    	return transactionDate; 
    }
    public void setTransactionDate(LocalDateTime transactionDate) { 
    	this.transactionDate = transactionDate; 
    }
    
    public String getRemarks() { 
    	return remarks; 
    }
    public void setRemarks(String remarks) { 
    	this.remarks = remarks; 
    }
}

