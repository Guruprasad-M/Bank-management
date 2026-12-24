package com.obs.bank.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.obs.bank.dto.LoginRequest;
import com.obs.bank.entity.Customer;
import com.obs.bank.entity.RegistrationRequest;
import com.obs.bank.repository.CustomerRepository;
import com.obs.bank.repository.FeedbackRepository;
import com.obs.bank.service.ManagerService;


@RestController
@RequestMapping("/api/manager")
@CrossOrigin(origins = "http://localhost:4200")
public class ManagerController {

    @Autowired
    private ManagerService managerService;
    
    @Autowired
    private FeedbackRepository feedbackRepo;

    @Autowired
    private CustomerRepository customerRepo;
    
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) 
    {
        boolean success = managerService.login(request.getEmail(), request.getPassword());
        return success ? "Manager login successful." : "Invalid manager credentials.";
    }


    @GetMapping("/requests")
    public List<RegistrationRequest> getPendingRequests() 
    {
        return managerService.viewPendingRequests();
    }

    @PutMapping("/approve/{id}")
    public String approveRequest(@PathVariable Long id) 
    {
        return managerService.approveRegistration(id);
    }

    @PutMapping("/reject/{id}")
    public String rejectRequest(@PathVariable Long id) 
    {
        return managerService.rejectRegistration(id);
    }

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() 
    {
        return managerService.viewAllCustomers();
    }

    @GetMapping("/viewdeletion-requests")
    public ResponseEntity<?> getPendingDeletionRequests() 
    {
        return ResponseEntity.ok(managerService.viewPendingDeletionRequests());
    }
    
    @CrossOrigin(origins = "http://localhost:4200")
    @PutMapping("/approvedeletion-requests/{id}")
    public ResponseEntity<?> approveDeletion(@PathVariable Long id) 
    {
        managerService.approveDeletion(id);
        return ResponseEntity.ok("Account deletion approved and customer removed.");
    }

    @PostMapping("/rejectdeletion-requests/{id}")
    public ResponseEntity<?> rejectDeletion(@PathVariable Long id, 
                                            @RequestBody(required = false) Map<String, String> body) 
    {
        managerService.rejectDeletion(id);
        return ResponseEntity.ok("Account deletion request rejected.");
    }
    
    @GetMapping("/feedbacks")
    public ResponseEntity<?> viewAllFeedbacks() 
    {
        return ResponseEntity.ok(feedbackRepo.findAll());
    }
    
    @GetMapping("/customers/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) 
    {
        var customer = customerRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        return ResponseEntity.ok(customer);
    }
}










