package com.finance.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @GetMapping
    public String getAllTransactions() {
        return "Get all transactions - to be implemented";
    }

    @PostMapping
    public String createTransaction() {
        return "Create transaction - to be implemented";
    }

    @GetMapping("/{id}")
    public String getTransactionById(@PathVariable Long id) {
        return "Get transaction by id - to be implemented";
    }

    @PutMapping("/{id}")
    public String updateTransaction(@PathVariable Long id) {
        return "Update transaction - to be implemented";
    }

    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        return "Delete transaction - to be implemented";
    }
}
