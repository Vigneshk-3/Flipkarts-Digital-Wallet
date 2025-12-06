package com.digital.wallet.exception;

public class InsuffiecientBalanceException extends RuntimeException{
    public InsuffiecientBalanceException(String accountName) {
        super("Insufficient balance in account: " + accountName);
    }
    
}
