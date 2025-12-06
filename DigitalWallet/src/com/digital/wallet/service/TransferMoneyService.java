package com.digital.wallet.service;

import java.math.BigDecimal;

import javax.security.auth.login.AccountNotFoundException;

import com.digital.wallet.model.Account;
import com.digital.wallet.repository.AccountRepository;
import com.digital.wallet.exception.InsuffiecientBalanceException;

public class TransferMoneyService {
    public AccountRepository accountRepository;

    public TransferMoneyService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void transferAmount(String fromAccountName, String toAccountName, BigDecimal amount) {

        try {
        Account fromAccount = accountRepository.getAccountByName(fromAccountName);
        Account toAccount = accountRepository.getAccountByName(toAccountName);

        if (fromAccount == null) {
            throw new AccountNotFoundException("Account not found for name: " + fromAccountName);
        }
        else if (toAccount == null) {
            throw new AccountNotFoundException("Account not found for name: " + toAccountName);
        }
        else if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Transfer amount must be positive");
            return;
        }
        else if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsuffiecientBalanceException(fromAccountName);
        }
        
        // Perform transfer
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        accountRepository.updateAccount(fromAccount.getAccountId(), fromAccount.getBalance());
        accountRepository.updateAccount(toAccount.getAccountId(), toAccount.getBalance());

        //Offer-1
        if (fromAccount.getBalance().compareTo(toAccount.getBalance()) == 0) {
            fromAccount.setBalance(fromAccount.getBalance().add(BigDecimal.valueOf(10.0)));
            toAccount.setBalance(toAccount.getBalance().add(BigDecimal.valueOf(10.0)));
            accountRepository.updateAccount(toAccount.getAccountId(), toAccount.getBalance());
            accountRepository.updateAccount(fromAccount.getAccountId(), fromAccount.getBalance());
            System.out.println("Bonus of F$" + 10.0 + " credited to " + fromAccountName + " and " + toAccountName +
                                     " for equal balances after transfer.");
        }

        System.out.println("Transferred F$" + amount + " from " + fromAccountName + " to " + toAccountName);
        } catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        } catch (InsuffiecientBalanceException e) {
            System.out.println(e.getMessage());
            return;
        }
    }
}
