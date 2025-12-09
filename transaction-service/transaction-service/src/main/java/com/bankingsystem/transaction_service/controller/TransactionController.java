package com.bankingsystem.transaction_service.controller;


import com.bankingsystem.transaction_service.model.Transaction;
import com.bankingsystem.transaction_service.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<Transaction> deposit(@RequestBody Map<String, Object> request) {
        String accountNumber = (String) request.get("accountNumber");
        // Handle both Integer and Double from JSON
        Double amount = Double.valueOf(request.get("amount").toString());
        return new ResponseEntity<>(transactionService.deposit(accountNumber, amount), HttpStatus.CREATED);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Transaction> withdraw(@RequestBody Map<String, Object> request) {
        String accountNumber = (String) request.get("accountNumber");
        Double amount = Double.valueOf(request.get("amount").toString());
        return new ResponseEntity<>(transactionService.withdraw(accountNumber, amount), HttpStatus.CREATED);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transfer(@RequestBody Map<String, Object> request) {
        String source = (String) request.get("sourceAccount");
        String dest = (String) request.get("destinationAccount");
        Double amount = Double.valueOf(request.get("amount").toString());
        return new ResponseEntity<>(transactionService.transfer(source, dest, amount), HttpStatus.CREATED);
    }

    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountNumber) {
        return ResponseEntity.ok(transactionService.getTransactions(accountNumber));
    }
}
