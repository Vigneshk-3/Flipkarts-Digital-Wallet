package com.digital.wallet.service;

import com.digital.wallet.model.Account;
import com.digital.wallet.repository.AccountRepository;

public class BalanceService {

    public AccountRepository accountRepository;

    public BalanceService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void getOverview() {
        System.out.println("\n--- Account Overview ---");
        for (Account account : accountRepository.accounts.values()) {
            System.out.println(account.getAccountName() + " F$" + account.getBalance());
        }
    }

    public void getStatement(String accountName) {
        System.out.println("\n--- Statement for " + accountName + " ---");
        Account account = accountRepository.getAccountByName(accountName);
        if (account != null) {
            System.out.println("Account: " + accountName + " ID: " + account.getAccountId());
            System.out.println("Balance: F$" + account.getBalance());
            // for (Account.Transaction txn : account.getTransactions()) {
            //     System.out.println(txn);
            // }
            System.out.println("Created: " + account.getCreatedAt());
        } else {
            System.out.println("Account not found: " + accountName);
        }
    }
}
