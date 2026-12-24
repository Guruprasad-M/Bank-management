package com.obs.bank.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Manager {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long managerId;

    @NotBlank private String name;
    @Email @Column(unique = true) private String email;
    @NotBlank private String password;

   
    public Long getManagerId() { 
    	return managerId; 
    }
    public void setManagerId(Long managerId) { 
    	this.managerId = managerId; 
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
}

