package com.bank.system.infrastructure.database.adapter;

import com.bank.system.domain.model.Account;
import com.bank.system.infrastructure.database.entity.AccountDbEntity;
import com.bank.system.infrastructure.database.jpa.AccountJpaRepository;
import com.bank.system.usecase.port.outbound.AccountRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class AccountRepositoryAdapter implements AccountRepositoryPort {
    private final AccountJpaRepository jpaRepository;

    public AccountRepositoryAdapter(AccountJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return jpaRepository.findByAccountNumber(accountNumber)
                .map(db -> new Account(db.getId(), db.getAccountNumber(), db.getBalance(), db.getAccountType(), db.getCreatedAt(), db.getUsername(), db.getPassword()));
    }

    @Override
    public Optional<Account> findByUsername(String username) {
        return jpaRepository.findByUsername(username)
                .map(db -> new Account(db.getId(), db.getAccountNumber(), db.getBalance(), db.getAccountType(), db.getCreatedAt(), db.getUsername(), db.getPassword()));
    }

    @Override
    public void save(Account account) {
        AccountDbEntity entity = jpaRepository.findByAccountNumber(account.getAccountNumber())
                .orElse(new AccountDbEntity());
        entity.setAccountNumber(account.getAccountNumber());
        entity.setBalance(account.getBalance());
        entity.setAccountType(account.getAccountType());
        entity.setUsername(account.getUsername());
        entity.setPassword(account.getPassword());
        jpaRepository.save(entity);
    }
}