package com.digital.wallet.model;

import java.util.UUID;

public class AccountNumberGenerator {
    public String generateAccountForUser(String accountId) {
        String accountNumber = "1" + Double.toString(Math.random()).substring(2, 11);
        return accountNumber;
    }
}
