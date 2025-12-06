package com.digital.wallet.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.digital.wallet.model.Account;
import com.digital.wallet.repository.AccountRepository;

public class OfferService {

    public AccountRepository accountRepository;

    public OfferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void addOfferForThreeUsers() {
        Map<String, Account> allUsers = accountRepository.getAllAccounts();
        List<Account> topUsers = allUsers.values().stream()
                .sorted((a, b) -> b.getBalance().compareTo(a.getBalance()))
                .limit(3)
                .collect(Collectors.toList());

        // System.out.println("\n--- Top Three Users by Balance ---");
        // for (Account user : topUsers) {
        //     System.out.println("User: " + user.getAccountName() + ", Balance: " + user.getBalance());
        // }

        List<Double> offers = List.of(10.0, 5.0, 2.0);
        for (int i = 0; i < topUsers.size(); i++) {

            accountRepository.updateAccount(topUsers.get(i).getAccountId(), topUsers.get(i).getBalance().add(BigDecimal.valueOf(offers.get(i))));
            
        }
        System.out.println("\n--- Top Three Users by Balance ---");
        for (Account user : topUsers) {
            System.out.println("User: " + user.getAccountName() + ", Balance: " + user.getBalance());
        }
        
    }
}
