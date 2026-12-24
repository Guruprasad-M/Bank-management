package com.obs.bank.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.TemporalAdjusters;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "Account")
public class Account {
    @Id
    private Long accountId;

    @Column(unique = true, nullable = false)
    private String accountNumber;

    @Column(unique = true, nullable = false)
    private String debitCardNumber;

    @Column(unique = true, nullable = false)
    private String creditCardNumber;

    @Column(length = 3)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String debitCvv;

    @Column(length = 3)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String creditCvv;

    private String debitExpiryDate;
    private String creditExpiryDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonBackReference
    private Customer customer;

    @NotBlank
    private String accountType; 

    @NotNull
    private Double balance = 1000.0;

    private LocalDateTime createdDate = LocalDateTime.now();

    private static final SecureRandom RNG = new SecureRandom();
    
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();


    @PrePersist
    public void generateAutoNumbers() 
    {
        
        if (this.accountNumber == null) 
        {
            this.accountNumber = String.valueOf(100000 + RNG.nextInt(900000));
        }

        
        if (this.creditCardNumber == null) 
        {
            long prefix = 2000300040000000L;
            long randomPart = Math.abs(RNG.nextLong()) % 100000000000000L; 
            String full = String.valueOf(prefix + randomPart);
            this.creditCardNumber = (full.length() >= 16) ? full.substring(0, 16) : String.format("%016d", Long.parseLong(full));
        }

        if (this.debitCardNumber == null) 
        {
            long prefix = 4000000000000000L;
            long randomPart = Math.abs(RNG.nextLong()) % 100000000000000L;
            String full = String.valueOf(prefix + randomPart);
            this.debitCardNumber = (full.length() >= 16) ? full.substring(0, 16) : String.format("%016d", Long.parseLong(full));
        }
        
        if (this.creditCvv == null) 
        {
            int cvv = RNG.nextInt(1000);
            this.creditCvv = String.format("%03d", cvv);
        }
        
        if (this.debitCvv == null) 
        {
            int cvv = RNG.nextInt(1000);
            this.debitCvv = String.format("%03d", cvv);
        }
        
        if (this.creditExpiryDate == null) 
        {
            YearMonth ym = YearMonth.now().plusYears(4); 
            this.creditExpiryDate = String.valueOf(ym.atEndOfMonth());
        }
        
        if (this.debitExpiryDate == null) 
        {
            YearMonth ym = YearMonth.now().plusYears(3); 
            this.debitExpiryDate = String.valueOf(ym.atEndOfMonth());
        }
    }

  
    public Long getAccountId() 
    { 
    	return accountId; 
    }
    public void setAccountId(Long accountId) 
    { 
    	this.accountId = accountId; 
    }

    public String getAccountNumber() 
    { 
    	return accountNumber; 
    }
    public void setAccountNumber(String accountNumber) 
    { 
    	this.accountNumber = accountNumber; 
    }

    public String getDebitCardNumber() 
    { 
    	return debitCardNumber; 
    }
    public void setDebitCardNumber(String debitCardNumber) 
    { 
    	this.debitCardNumber = debitCardNumber; 
    }

    public String getCreditCardNumber() 
    { 
    	return creditCardNumber; 
    }
    public void setCreditCardNumber(String creditCardNumber) 
    { 
    	this.creditCardNumber = creditCardNumber; 
    }

    public String getDebitCvv() 
    { 
    	return debitCvv; 
    }
    public void setDebitCvv(String debitCvv) 
    { 
    	this.debitCvv = debitCvv; 
    }

    public String getCreditCvv() 
    { 
    	return creditCvv; 
    }
    public void setCreditCvv(String creditCvv) 
    { 
    	this.creditCvv = creditCvv; 
    }

    public String getDebitExpiryDate() 
    { 
    	return debitExpiryDate; 
    }
    public void setDebitExpiryDate(String debitExpiryDate) 
    { 
    	this.debitExpiryDate = debitExpiryDate; 
    }

    public String getCreditExpiryDate() 
    { 
    	return creditExpiryDate; 
    }
    public void setCreditExpiryDate(LocalDate creditExpiry) 
    { 
    	this.creditExpiryDate = creditExpiryDate; 
    }

    public Customer getCustomer() 
    { 
    	return customer; 
    }
    public void setCustomer(Customer customer) 
    { 
    	this.customer = customer; 
    }

    public String getAccountType() 
    { 
    	return accountType; 
    }
    public void setAccountType(String accountType) 
    { 
    	this.accountType = accountType; 
    }

    public Double getBalance() 
    { 
    	return balance; 
    	
   }
    public void setBalance(Double balance) 
    { 
    	this.balance = balance; 
    }

    public LocalDateTime getCreatedDate() 
    { 
    	return createdDate; 
    }
    public void setCreatedDate(LocalDateTime createdDate) 
    { 
    	this.createdDate = createdDate; 
    }

    public Account() { }

    public Account(Long accountId, String accountNumber, Customer customer, @NotBlank String accountType, @NotNull Double balance, LocalDateTime createdDate,
                   String creditCardNumber, String debitCardNumber,
                   String creditCvv, String debitCvv,
                   String creditExpiryDate, String debitExpiryDate) 
    {
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.accountType = accountType;
        this.balance = balance;
        this.createdDate = createdDate;
        this.creditCardNumber = creditCardNumber;
        this.debitCardNumber = debitCardNumber;
        this.creditCvv = creditCvv;
        this.debitCvv = debitCvv;
        this.creditExpiryDate = creditExpiryDate;
        this.debitExpiryDate = debitExpiryDate;
    }

    @Override
    public boolean equals(Object o) 
    {
        if (this == o) 
        	return true;
        if (!(o instanceof Account)) 
        	return false;
        
        Account account = (Account) o;
        return Objects.equals(accountId, account.accountId);
    }

    @Override
    public int hashCode() 
    {
        return Objects.hash(accountId);
    }
}
