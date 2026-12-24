package com.obs.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.obs.bank.dto.AccountNumberDto;
import com.obs.bank.entity.Account;
import com.obs.bank.entity.Customer;
import com.obs.bank.repository.AccountRepository;
import com.obs.bank.repository.CustomerRepository;
import com.obs.bank.service.AccountService;

@RestController
@RequestMapping("/transaction")
@CrossOrigin("*")
public class AccountNumberController {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private AccountService accserv;

    @PostMapping("/transferByAccount")
    public String transfer(@RequestBody AccountNumberDto dto) 
    {
        Double amount = dto.getAmount();
        if (amount == null || amount <= 0)
            return "Amount must be greater than zero";

        Account fromAccount = findAccountByAnyIdentifier(dto.getFromAccountNumber(), null);
        Account toAccount = findAccountByAnyIdentifier(dto.getToAccountNumber(), dto.getToUpiId());

        if (fromAccount == null)
            return "Sender account not found.";

        if (toAccount == null)
            return "Receiver account not found.";

        if (fromAccount.getAccountId().equals(toAccount.getAccountId()))
            return "Cannot transfer to the same account.";

        return accserv.transferByAccount(fromAccount, toAccount, amount, dto.getRemarks());
    }

    private Account findAccountByAnyIdentifier(String accNo, String upiId) 
    {
        if (accNo != null && accountRepo.findByAccountNumber(accNo).isPresent()) 
        {
            return accountRepo.findByAccountNumber(accNo).get();
        }
        
        if (upiId != null) {
            Customer cust = customerRepo.findByUpiId(upiId).orElse(null);
            if (cust != null && !cust.getAccounts().isEmpty()) 
            {
                return cust.getAccounts().get(0);
            }
        }
 
        return null;
    }
}
