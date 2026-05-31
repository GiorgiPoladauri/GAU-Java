package com.bank.system.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final Long id;
    private final Account sourceAccount;
    private final Account destinationAccount;
    private final BigDecimal amount;
    private final String transactionType;
    private final String description;
    private final LocalDateTime timestamp;

    public Transaction(Long id, Account sourceAccount, Account destinationAccount, BigDecimal amount, String transactionType, String description, LocalDateTime timestamp) {
        this.id = id;
        this.sourceAccount = sourceAccount;
        this.destinationAccount = destinationAccount;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public Account getSourceAccount() { return sourceAccount; }
    public Account getDestinationAccount() { return destinationAccount; }
    public BigDecimal getAmount() { return amount; }
    public String getTransactionType() { return transactionType; }
    public String getDescription() { return description; }
    public LocalDateTime getTimestamp() { return timestamp; }
}