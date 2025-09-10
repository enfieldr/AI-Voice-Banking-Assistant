package com.ai.banking.model;

import java.time.LocalDateTime;

public class Transaction {
    private int txnId;
    private int accountId;
    private double amount;
    private String type; // e.g., "debit" or "credit"
    private LocalDateTime timestamp;
    private String recipient;

    public Transaction(int txnId, int accountId, double amount, String type, LocalDateTime timestamp, String recipient) {
        this.txnId = txnId;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
        this.timestamp = timestamp;
        this.recipient = recipient;
    }

    public int getTxnId() {
        return txnId;
    }

    public void setTxnId(int txnId) {
        this.txnId = txnId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
}