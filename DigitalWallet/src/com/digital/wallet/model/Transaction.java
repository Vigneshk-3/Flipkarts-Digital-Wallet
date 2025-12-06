package com.digital.wallet.model;

public class Transaction {
    private String transactionId;
    private String receivedFrom;
    private String sentTo;
    private double amount;

    public Transaction(String transactionId, String receivedFrom, String sentTo, double amount) {
        this.transactionId = transactionId;
        this.receivedFrom = receivedFrom;
        this.sentTo = sentTo;
        this.amount = amount;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getReceivedFrom() {
        return receivedFrom;
    }

    public String getSentTo() {
        return sentTo;
    }

    public double getAmount() {
        return amount;
    }
}