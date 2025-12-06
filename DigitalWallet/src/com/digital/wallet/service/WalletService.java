package com.digital.wallet.service;

import com.digital.wallet.repository.AccountRepository;

import java.math.BigDecimal;

import com.digital.wallet.model.Account;
import com.digital.wallet.model.AccountNumberGenerator;

public class WalletService {

    public AccountRepository accountRepository;
    private AccountNumberGenerator accountNumberGenerator;

    public WalletService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
        this.accountNumberGenerator = new AccountNumberGenerator();
    }

    public void CreateWallet(String accountName, BigDecimal amount) {
        String accountId = accountNumberGenerator.generateAccountForUser(accountName);
        
        if (accountRepository.getAccountByName(accountName) != null) {
            System.out.println("Wallet already exists for account name: " + accountName);
            return;
        } else if (amount.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Amount cannot be negative.. Please provide a valid amount to create wallet!");
            return;
        } else if (accountName == null) {
            System.out.println("Account name cannot be empty. Please provide a valid account name!");
            return;
        }

        accountRepository.addAccount(new Account(accountId, accountName, amount));
        System.out.println(" Flipkart Digital Wallet Created for " + accountName + ", Account ID: " + accountId + "!");
    }
}
