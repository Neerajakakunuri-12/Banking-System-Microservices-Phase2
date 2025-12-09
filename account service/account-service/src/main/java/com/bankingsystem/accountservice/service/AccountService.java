package com.bankingsystem.accountservice.service;

import com.bankingsystem.accountservice.dto.CreateAccountRequest;
import com.bankingsystem.accountservice.exception.AccountNotFoundException;
import com.bankingsystem.accountservice.exception.InsufficientBalanceException;
import com.bankingsystem.accountservice.model.Account;
import com.bankingsystem.accountservice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    private final Random random = new Random();

    public Account createAccount(CreateAccountRequest request) {
        Account account = new Account();
        account.setHolderName(request.getHolderName());
        account.setAccountNumber(generateAccountNumber(request.getHolderName()));
        // Balance 0.0 and Status ACTIVE are set in constructor
        return accountRepository.save(account);
    }

    public Account getAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }

    /**
     * This method is called by the Transaction Service to add or remove money.
     * amount can be positive (Deposit) or negative (Withdrawal).
     */
    public Account updateBalance(String accountNumber, double amount) {
        Account account = getAccount(accountNumber);

        double newBalance = account.getBalance() + amount;

        if (newBalance < 0) {
            throw new InsufficientBalanceException("Insufficient funds for this transaction.");
        }

        account.setBalance(newBalance);
        return accountRepository.save(account);
    }

    // Helper to generate ID (same as Phase 1)
    private String generateAccountNumber(String name) {
        String prefix = name.length() > 2 ? name.substring(0, 2).toUpperCase() : "XX";
        int num = 1000 + random.nextInt(9000);
        return prefix + num;
    }
}