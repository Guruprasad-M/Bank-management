package com.obs.bank.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.obs.bank.repository.*;
import com.obs.bank.entity.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepo;
    private final RegistrationRequestRepository regRepo;
    private final AccountRepository accountRepo;
    private final AccountDeletionRequestRepository delRepo;
    private final FeedbackRepository feedbackRepo;
   

    public CustomerService(CustomerRepository customerRepo, RegistrationRequestRepository regRepo, AccountRepository accountRepo, AccountDeletionRequestRepository delRepo, FeedbackRepository feedbackRepo) {
        this.customerRepo = customerRepo;
        this.regRepo = regRepo;
        this.accountRepo = accountRepo;
        this.delRepo = delRepo;
        this.feedbackRepo=feedbackRepo;
    }

    @Transactional
    public RegistrationRequest createRegistration(Customer c) 
    {
        if (customerRepo.findByEmail(c.getEmail()).isPresent()) 
        	throw new IllegalArgumentException("Email already registered");
        
        if (customerRepo.findByUpiId(c.getUpiId()).isPresent()) 
        	throw new IllegalArgumentException("UPI ID already taken");
        
        c.setStatus("PENDING");
        Customer saved = customerRepo.save(c);       
        customerRepo.flush();
        
        RegistrationRequest rr = new RegistrationRequest();
        rr.setRequestDate(LocalDateTime.now());
        rr.setStatus("PENDING");
        rr.setCustomer(saved);

        return regRepo.save(rr);
    }

    public Optional<Customer> login(String email, String password) 
    {  	
        var opt = customerRepo.findByEmail(email);
        if (opt.isPresent()) 
        {
            var c = opt.get();
            
            
            if (!"APPROVED".equals(c.getStatus())) 
            	throw new IllegalStateException("Account not active");
            
            if (c.getPassword().equals(password)) 
            	return Optional.of(c);
            
            else 
            	throw new IllegalArgumentException("Invalid credentials");
        }
        
        throw new IllegalArgumentException("User not found");
    }
    
    public Customer createUpiId(Customer customer) 
    {
        if (customer.getUpiId() == null || customer.getUpiId().isBlank()) 
        {
            String namePart = customer.getName().toLowerCase().replaceAll("[^a-z0-9]", "");
            String random = String.valueOf((int) (Math.random() * 10000));
            customer.setUpiId(namePart + random + "@bank");
        }
        return customerRepo.save(customer);
    }

    
    public Optional<Customer> findById(Long id) 
    { 
    	return customerRepo.findById(id); 
    }
    
    public Customer save(Customer customer) 
    {
        return customerRepo.save(customer);
    }

    @Transactional
    public Customer updateProfile(Long id, Customer update) 
    {
        Customer c = customerRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        
        if (update.getPhone() != null) 
        	c.setPhone(update.getPhone());
        
        if (update.getAddress() != null) 
        	c.setAddress(update.getAddress());
        
        if(update.getName() != null) 
        	c.setName(update.getName());
        
        if(update.getEmail()!=null) 
        	c.setEmail(update.getEmail());
        
        if(update.getPassword()!=null) 
        	c.setPassword(update.getPassword());
        
        return customerRepo.save(c);
    }
    
    @Transactional
    public AccountDeletionRequest requestAccountDeletion(Long customerId, String reason) 
    {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
     
        AccountDeletionRequest req = new AccountDeletionRequest();
        req.setCustomer(customer);
        req.setReason(reason);
        req.setStatus("PENDING");
        
        return delRepo.save(req);
    }
    
    public Feedback submitFeedback(Long customerId, String message) 
    {
        Customer customer = customerRepo.findById(customerId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        
        Feedback feedback = new Feedback();
        feedback.setCustomer(customer);
        feedback.setMessage(message);
        return feedbackRepo.save(feedback);
    }
}
