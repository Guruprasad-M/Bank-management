package com.obs.bank.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.obs.bank.entity.Account;
import com.obs.bank.entity.AccountDeletionRequest;
import com.obs.bank.entity.Customer;
import com.obs.bank.entity.RegistrationRequest;
import com.obs.bank.repository.AccountDeletionRequestRepository;
import com.obs.bank.repository.AccountRepository;
import com.obs.bank.repository.CustomerRepository;
import com.obs.bank.repository.RegistrationRequestRepository;

import jakarta.transaction.Transactional;

@Service
public class ManagerService {

    @Autowired
    private CustomerRepository customerRepo;
    
    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private RegistrationRequestRepository requestRepo;
    
    @Autowired
    private AccountDeletionRequestRepository delRepo;
    private static final String MANAGER_EMAIL = "manager@bank.com";
    private static final String MANAGER_PASSWORD = "manager123";

    public boolean login(String email, String password) 
    {
        return MANAGER_EMAIL.equals(email) && MANAGER_PASSWORD.equals(password);
    }

    public String approveRegistration(Long requestId) 
    {
        Optional<RegistrationRequest> requestOpt = requestRepo.findById(requestId);
        
        if (requestOpt.isPresent()) 
        {
            RegistrationRequest request = requestOpt.get();
            
            System.out.println("APPROVED");
            request.setStatus("APPROVED");
            
            Customer c = customerRepo.findById(requestId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
            c.setStatus("APPROVED");
            customerRepo.save(c);
            
           Account account=new Account();
           account.setAccountId(c.getCustomerId());
           account.setCustomer(c);
           account.setAccountType("SAVINGS");
           
           accountRepo.save(account);
           requestRepo.save(request);
            
           return "Customer registration approved.";
        } 
        else 
        {
            return "Request not found.";
        }
    }

    public String rejectRegistration(Long requestId) 
    {
        Optional<RegistrationRequest> requestOpt = requestRepo.findById(requestId);
        
        if (requestOpt.isPresent()) 
        {
            RegistrationRequest request = requestOpt.get();
            request.setStatus("REJECTED");            
            requestRepo.save(request);
            
            Customer c = customerRepo.findById(requestId).orElseThrow(() -> new IllegalArgumentException("Customer not found"));
            c.setStatus("REJECTED");
            customerRepo.save(c);
            return "Customer registration rejected.";
        } 
        else 
        {
            return "Request not found.";
        }
    }

    public List<RegistrationRequest> viewPendingRequests() 
    {
    	
        return requestRepo.findByStatus("PENDING");
    }

    public List<Customer> viewAllCustomers() 
    {
        return customerRepo.findAll();
    }

    public String deleteCustomer(Long customerId) 
    {
        if (customerRepo.existsById(customerId)) 
        {
            customerRepo.deleteById(customerId);
            return "Customer deleted successfully.";
        } 
        else 
        {
            return "Customer not found.";
        }
    }
    
    public List<AccountDeletionRequest> viewPendingDeletionRequests() 
    {
        return delRepo.findByStatus("PENDING");
    }
    
    @Transactional
    public void approveDeletion(Long requestId) 
    {
        AccountDeletionRequest req = delRepo.findById(requestId).orElseThrow(() -> new IllegalArgumentException("Deletion request not found"));
       
        Customer customer = req.getCustomer();
        
        if(customer==null)
        		throw new IllegalStateException("This deletion request has no linked customer");
       
        delRepo.delete(req);  
        customerRepo.delete(customer);
    }

    @Transactional
    public void rejectDeletion(Long requestId) 
    {
        AccountDeletionRequest req = delRepo.findById(requestId).orElseThrow(() -> new IllegalArgumentException("Deletion request not found"));
        
        req.setStatus("REJECTED");
       
        delRepo.save(req);
    }
}












