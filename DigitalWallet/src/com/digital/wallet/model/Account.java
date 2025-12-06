package com.digital.wallet.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Account {
    public String accountId;
    public String accountName;
    private List<Transaction> transactions;
    private LocalDate createdAt;
    private BigDecimal balance; 

    public Account(String accountId, String accountName, List<Transaction> transactions, LocalDate createdAt, BigDecimal balance) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.transactions = transactions;
        this.createdAt = createdAt;
        this.balance = balance;
    }

    public Account(String accountId, String accountName, BigDecimal balance) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.createdAt = LocalDate.now();
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }
    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

}
