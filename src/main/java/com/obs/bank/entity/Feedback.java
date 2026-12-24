package com.obs.bank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feedbackId;

    @ManyToOne
   
    private Customer customer;

    private String message;
    private LocalDateTime date = LocalDateTime.now();

    public Long getFeedbackId() { 
    	return feedbackId; 
    }
    public void setFeedbackId(Long feedbackId) { 
    	this.feedbackId = feedbackId; 
    }
    
    public Customer getCustomer() { 
    	return customer; 
    }
    public void setCustomer(Customer customer) { 
    	this.customer = customer; 
    }
    
    public String getMessage() { 
    	return message; 
    }
    public void setMessage(String message) { 
    	this.message = message; 
    }
    
    public LocalDateTime getDate() { 
    	return date; 
    }
    public void setDate(LocalDateTime date) { 
    	this.date = date; 
    }
}
