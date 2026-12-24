package com.obs.bank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RegistrationRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    @ManyToOne(optional = false)
    @JoinColumn(name="customer_id", nullable=false)
    private Customer customer;


    private String status = "PENDING"; 
    private LocalDateTime requestDate = LocalDateTime.now();

    public Long getRequestId() { 
    	return requestId; 
    }
    public void setRequestId(Long requestId) { 
    	this.requestId = requestId; 
    }
    
    public Customer getCustomer() { 
    	return customer; 
    }
    public void setCustomer(Customer customer) { 
    	this.customer = customer; 
    }
    
    public String getStatus() { 
    	return status; 
    }
    public void setStatus(String status) { 
    	this.status = status; 
    }
    
    public LocalDateTime getRequestDate() { 
    	return requestDate; 
    }
    public void setRequestDate(LocalDateTime requestDate) { 
    	this.requestDate = requestDate; 
    }
}
