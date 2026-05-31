package com.bank.system.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Account {
    private final Long id;
    private final String accountNumber;
    private BigDecimal balance;
    private final String accountType;
    private final LocalDateTime createdAt;
    private final String username;
    private final String password;

    public Account(Long id, String accountNumber, BigDecimal balance, String accountType, LocalDateTime createdAt, String username, String password) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.createdAt = createdAt;
        this.username = username;
        this.password = password;
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("თანხა უნდა იყოს ნულზე მეტი.");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new IllegalStateException("არასაკმარისი ბალანსი ტრანზაქციისთვის.");
        }
        this.balance = this.balance.subtract(amount);
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("დეპოზიტის თანხა უნდა იყოს დადებითი.");
        }
        this.balance = this.balance.add(amount);
    }

    public Long getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public BigDecimal getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}