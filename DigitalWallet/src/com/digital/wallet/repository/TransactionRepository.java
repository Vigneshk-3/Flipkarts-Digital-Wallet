package com.digital.wallet.repository;

import com.digital.wallet.model.Transaction;
import java.util.HashMap;
import java.util.Map;

public class TransactionRepository {
    public Map<String, Transaction> transactions = new HashMap<>(); // In-memory storage for transactions

    public void addTransaction(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
    }

    public Transaction getTransactionById(String id) {
        return transactions.get(id);
    }


}