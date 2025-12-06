package com.digital.wallet.exception;

public class TransactionsNotFoundException extends RuntimeException {
    public TransactionsNotFoundException(String accountId) {
        super("No transactions found for account with id: " + accountId);
    }
    
}
