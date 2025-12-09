package com.bankingsystem.transaction_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;

// "account-service" must match the name in the Account Service's application.properties
@FeignClient(name = "account-service")
public interface AccountClient {

    @PutMapping("/api/accounts/{accountNumber}/balance")
    void updateBalance(@PathVariable("accountNumber") String accountNumber,
                       @RequestBody Map<String, Double> request);
}
