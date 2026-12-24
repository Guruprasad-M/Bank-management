package com.obs.bank.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import com.obs.bank.service.AccountService;
import com.obs.bank.entity.Transaction;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {
	
    private final AccountService accountService;

    public AccountController(AccountService accountService) 
    { 
    	this.accountService = accountService; 
    }

    public static class AmountDTO 
    { 
    	@NotNull public Double amount; 
    }

    @PostMapping("/{customerId}/deposit")
    public ResponseEntity<String> deposit(@PathVariable Long customerId, @Valid @RequestBody AmountDTO dto) 
    {
        Transaction t = accountService.deposit(customerId, dto.amount);
        return ResponseEntity.ok("Transaction Succesful");
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<String> withdraw(@PathVariable Long id, @Valid @RequestBody AmountDTO dto) 
    {
        Transaction t = accountService.withdraw(id, dto.amount);
        return ResponseEntity.ok("Transaction Succesful");
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<?> history(@PathVariable Long id) 
    {
        return ResponseEntity.ok(accountService.getHistory(id));
    }
}
