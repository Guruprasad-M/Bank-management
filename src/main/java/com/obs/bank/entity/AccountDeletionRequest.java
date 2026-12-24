package com.obs.bank.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class AccountDeletionRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deleteRequestId;

    @ManyToOne(optional = true)
    @JoinColumn(name = "customer_id", nullable = false) 
    @JsonBackReference
    private Customer customer;

    @ManyToOne
    private Manager manager;

    private String reason;
    private String status = "PENDING"; 
    private LocalDateTime requestDate = LocalDateTime.now();
    
	public Long getDeleteRequestId() {
		return deleteRequestId;
	}
	public void setDeleteRequestId(Long deleteRequestId) {
		this.deleteRequestId = deleteRequestId;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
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
