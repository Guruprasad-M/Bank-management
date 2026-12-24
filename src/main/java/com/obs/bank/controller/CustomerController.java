package com.obs.bank.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import com.obs.bank.dto.*;
import com.obs.bank.entity.*;
import com.obs.bank.service.*;

@RestController
@RequestMapping("/api/customers")
@Validated
public class CustomerController {
	
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) 
    {
        this.customerService = customerService;
    }

    @PostMapping("/requests")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) 
    {
        Customer c = new Customer();
        c.setName(req.name); 
        c.setEmail(req.email); 
        c.setPassword(req.password);
        c.setPhone(req.phone); 
        c.setAddress(req.address); 
        
        var rr = customerService.createRegistration(c);
        return ResponseEntity.ok(rr);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) 
    {
        var opt = customerService.login(req.email, req.password);
        return ResponseEntity.ok(opt.get());
    }

   
    @PutMapping("/{id}/profile")
    public ResponseEntity<?> updateProfile(@PathVariable Long id, @RequestBody CustomerProfileDto update) 
    {
        var existingOpt = customerService.findById(id);
        if (existingOpt.isEmpty()) 
        {
            return ResponseEntity.notFound().build();
        }

        Customer existing = existingOpt.get();

        if (update.getName() != null && !update.getName().isBlank() && !"string".equalsIgnoreCase(update.getName())) 
        {
            existing.setName(update.getName());
        }

        if (update.getPhone() != null && !update.getPhone().isBlank() && !"string".equalsIgnoreCase(update.getPhone())) 
        {
            if (!update.getPhone().matches("^[0-9]{10}$")) 
            {
                return ResponseEntity.badRequest().body(Map.of("error", "Phone number must be 10 digits"));
            }
            
            existing.setPhone(update.getPhone());
        }

        if (update.getAddress() != null && !update.getAddress().isBlank() && !"string".equalsIgnoreCase(update.getAddress())) 
        {
            existing.setAddress(update.getAddress());
        }

        if (update.getEmail() != null && !update.getEmail().isBlank() && !"string".equalsIgnoreCase(update.getEmail())) 
        {
            if (!update.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) 
            {
                return ResponseEntity.badRequest().body(Map.of("error", "Invalid email format"));
            }
            
            existing.setEmail(update.getEmail());
        }

        if (update.getPassword() != null && !update.getPassword().isBlank() && !"string".equalsIgnoreCase(update.getPassword())) 
        {
            
            if (!update.getPassword().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) 
            {
                return ResponseEntity.badRequest().body(Map.of("error", 
                    "Password must be at least 8 characters long, include upper/lower case letters, a number, and a special character"));
            }
            
            existing.setPassword(update.getPassword());
        }

        Customer saved = customerService.save(existing);

        CustomerProfileDto dto = new CustomerProfileDto(saved.getName(), saved.getEmail(), saved.getPassword(), saved.getPhone(), saved.getAddress());

        return ResponseEntity.ok(dto);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable Long id) 
    {
        return ResponseEntity.of(customerService.findById(id));
    }
    
    @PostMapping("/{id}/delete-request")
    public ResponseEntity<?> requestDeletion(@PathVariable Long id, @RequestBody DeletionRequestDto body) 
    {
        String reason = (body != null && body.getReason() != null)
                ? body.getReason()
                : "No reason provided";

        var request = customerService.requestAccountDeletion(id, reason);
        return ResponseEntity.ok(request);
    }
    
    @PostMapping("/{id}/feedback")
    public ResponseEntity<?> giveFeedback(@PathVariable Long id, @RequestBody FeedbackRequestDto feedbackRequest) 
    {
        var feedback = customerService.submitFeedback(id, feedbackRequest.getMessage());
        return ResponseEntity.ok(feedback);
    }

}

