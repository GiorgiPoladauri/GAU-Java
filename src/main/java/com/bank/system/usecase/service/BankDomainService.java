package com.bank.system.usecase.service;

import com.bank.system.domain.model.Account;
import com.bank.system.domain.model.Transaction;
import com.bank.system.usecase.port.inbound.BankUseCase;
import com.bank.system.usecase.port.outbound.AccountRepositoryPort;
import com.bank.system.usecase.port.outbound.TransactionRepositoryPort;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BankDomainService implements BankUseCase {

    private final AccountRepositoryPort accountRepositoryPort;
    private final TransactionRepositoryPort transactionRepositoryPort;

    public BankDomainService(AccountRepositoryPort accountRepositoryPort, TransactionRepositoryPort transactionRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
        this.transactionRepositoryPort = transactionRepositoryPort;
    }

    @Override
    public Account login(String username, String password) {
        Account account = accountRepositoryPort.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("მომხმარებელი მოცემული სახელით ვერ მოიძებნა."));

        if (!account.getPassword().equals(password)) {
            throw new IllegalArgumentException("შეყვანილი პაროლი არასწორია.");
        }
        return account;
    }

    @Override
    public Account getAccountDetails(String accountNumber) {
        return accountRepositoryPort.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("ანგარიში მითითებული ნომრით ვერ მოიძებნა."));
    }

    @Override
    public List<Transaction> getTransactionHistory(Long accountId) {
        return transactionRepositoryPort.findByAccountId(accountId);
    }

    @Override
    public void transferFunds(String sourceNumber, String destNumber, BigDecimal amount, String description) {
        if (sourceNumber.equalsIgnoreCase(destNumber)) {
            throw new IllegalArgumentException("ტრანზაქცია საკუთარ თავთან შეუძლებელია.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("გადარიცხვის თანხა უნდა აღემატებოდეს 0-ს.");
        }

        Account source = getAccountDetails(sourceNumber);
        Account dest = getAccountDetails(destNumber);

        source.withdraw(amount);
        dest.deposit(amount);

        accountRepositoryPort.save(source);
        accountRepositoryPort.save(dest);

        Transaction transaction = new Transaction(null, source, dest, amount, "TRANSFER", description, LocalDateTime.now());
        transactionRepositoryPort.logTransaction(transaction);
    }
}