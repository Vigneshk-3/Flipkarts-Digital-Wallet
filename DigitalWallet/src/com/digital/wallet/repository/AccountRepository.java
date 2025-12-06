package com.digital.wallet.repository;

import com.digital.wallet.model.Account;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class AccountRepository {
    public Map<String, Account> accounts = new HashMap<>(); // In-memory storage for accounts

    public void addAccount(Account account) {
        accounts.put(account.getAccountId(), account);
    }

    public Account getAccountById(String id) {
        return accounts.get(id);
    }

    public Account getAccountByName(String accountName) {
        return accounts.values().stream()
                .filter(account -> account.getAccountName().equals(accountName))
                .findFirst()
                .orElse(null);
    }

    public void updateAccount(String accountId, BigDecimal balance) {
        Account account = accounts.get(accountId);
        if (account != null) {
            account.setBalance(balance);
            accounts.put(accountId, account);
        }
    }

    public Map<String, Account> getAllAccounts() {
        return accounts;
    }
}