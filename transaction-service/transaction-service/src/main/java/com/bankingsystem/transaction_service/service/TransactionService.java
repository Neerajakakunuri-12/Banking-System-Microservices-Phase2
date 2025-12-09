package com.bankingsystem.transaction_service.service;


import com.bankingsystem.transaction_service.client.AccountClient;
import com.bankingsystem.transaction_service.model.Transaction;
import com.bankingsystem.transaction_service.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountClient accountClient;

    public Transaction deposit(String accountNumber, Double amount) {
        // 1. Update Balance in Account Service
        Map<String, Double> request = new HashMap<>();
        request.put("amount", amount); // Positive for deposit
        accountClient.updateBalance(accountNumber, request);

        // 2. Save Transaction Record
        Transaction transaction = new Transaction();
        transaction.setSourceAccount(accountNumber);
        transaction.setAmount(amount);
        transaction.setType("DEPOSIT");
        return transactionRepository.save(transaction);
    }

    public Transaction withdraw(String accountNumber, Double amount) {
        // 1. Update Balance in Account Service (Send Negative Amount)
        Map<String, Double> request = new HashMap<>();
        request.put("amount", -amount); // Negative for withdrawal
        accountClient.updateBalance(accountNumber, request);

        // 2. Save Transaction Record
        Transaction transaction = new Transaction();
        transaction.setSourceAccount(accountNumber);
        transaction.setAmount(amount);
        transaction.setType("WITHDRAW");
        return transactionRepository.save(transaction);
    }

    public Transaction transfer(String sourceAccount, String destinationAccount, Double amount) {
        // 1. Deduct from Source
        Map<String, Double> withdrawRequest = new HashMap<>();
        withdrawRequest.put("amount", -amount);
        accountClient.updateBalance(sourceAccount, withdrawRequest);

        // 2. Add to Destination
        Map<String, Double> depositRequest = new HashMap<>();
        depositRequest.put("amount", amount);
        accountClient.updateBalance(destinationAccount, depositRequest);

        // 3. Save Transaction Record
        Transaction transaction = new Transaction();
        transaction.setSourceAccount(sourceAccount);
        transaction.setDestinationAccount(destinationAccount);
        transaction.setAmount(amount);
        transaction.setType("TRANSFER");
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return transactionRepository.findBySourceAccount(accountNumber);
    }
}
