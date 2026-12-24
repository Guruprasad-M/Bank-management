package com.obs.bank.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotBlank
    private String name;
    
    @OneToMany(mappedBy = "customer", cascade=CascadeType.REMOVE)
    @JsonManagedReference
    private List<Account> accounts = new ArrayList<>();

	@Email(message="Invalid mail")
    @NotBlank
    @Column(unique = true)
    private String email;

    @NotBlank
    private String password;

    @Pattern(regexp = "^[0-9]{10}$")
    private String phone;

    private String address;

    @Column(unique = true)
    
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistrationRequest> registrationRequests=new ArrayList<>();

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AccountDeletionRequest> deletionRequests=new ArrayList<>();

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Feedback> feedbacks = new ArrayList<>();

    @PrePersist
    public void generateUpiId() {
        if (this.upiId == null || this.upiId.isBlank()) {
            String usernamePart = name != null
                    ? name.toLowerCase().replaceAll("[^a-z0-9]", "")
                    : "user";
            String randomSuffix = String.valueOf((int) (Math.random() * 10000));
            this.upiId = usernamePart + randomSuffix + "@bank";
        }
    }
    
    
    private String upiId;

    private String status = "PENDING";

    private LocalDateTime createdDate = LocalDateTime.now();
    
    public List<Account> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}

    public Long getCustomerId() { 
    	return customerId; 
    }
    public void setCustomerId(Long customerId) { 
    	this.customerId = customerId;
    }
    
    public String getName() { 
    	return name; 
    }
    public void setName(String name) { 
    	this.name = name;
    }
    
    public String getEmail() { 
    	return email; 
    }
    public void setEmail(String email) { 
    	this.email = email; 
    }
    
    public String getPassword() { 
    	return password; 
    }
    public void setPassword(String password) { 
    	this.password = password; 
    }
    
    public String getPhone() { 
    	return phone; 
    }
    public void setPhone(String phone) { 
    	this.phone = phone; 
    }
    
    public String getAddress() { 
    	return address; 
    }
    public void setAddress(String address) { 
    	this.address = address; 
    }
    
    public String getUpiId() { 
    	return upiId; 
    }
    public void setUpiId(String upiId) { 
    	this.upiId = upiId; 
    }
    
    public String getStatus() { 
    	return status; 
    }
    public void setStatus(String status) { 
    	this.status = status; 
    }
    
    public LocalDateTime getCreatedDate() { 
    	return createdDate; 
    }
    public void setCreatedDate(LocalDateTime createdDate) { 
    	this.createdDate = createdDate; 
    }
}

