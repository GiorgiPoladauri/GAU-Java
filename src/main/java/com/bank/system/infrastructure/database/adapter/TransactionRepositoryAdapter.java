package com.bank.system.infrastructure.database.adapter;

import com.bank.system.domain.model.Account;
import com.bank.system.domain.model.Transaction;
import com.bank.system.infrastructure.database.entity.AccountDbEntity;
import com.bank.system.infrastructure.database.entity.TransactionDbEntity;
import com.bank.system.infrastructure.database.jpa.AccountJpaRepository;
import com.bank.system.infrastructure.database.jpa.TransactionJpaRepository;
import com.bank.system.usecase.port.outbound.TransactionRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final TransactionJpaRepository transactionJpaRepository;
    private final AccountJpaRepository accountJpaRepository;

    public TransactionRepositoryAdapter(TransactionJpaRepository transactionJpaRepository, AccountJpaRepository accountJpaRepository) {
        this.transactionJpaRepository = transactionJpaRepository;
        this.accountJpaRepository = accountJpaRepository;
    }

    @Override
    public void logTransaction(Transaction tx) {
        TransactionDbEntity entity = new TransactionDbEntity();
        entity.setAmount(tx.getAmount());
        entity.setTransactionType(tx.getTransactionType());
        entity.setDescription(tx.getDescription());

        AccountDbEntity source = accountJpaRepository.findById(tx.getSourceAccount().getId()).orElseThrow();
        AccountDbEntity dest = accountJpaRepository.findById(tx.getDestinationAccount().getId()).orElseThrow();

        entity.setSourceAccount(source);
        entity.setDestinationAccount(dest);
        transactionJpaRepository.save(entity);
    }

    @Override
    public List<Transaction> findByAccountId(Long accountId) {
        return transactionJpaRepository.findHistoryByAccountId(accountId).stream().map(db -> {
            AccountDbEntity srcDb = db.getSourceAccount();
            AccountDbEntity dstDb = db.getDestinationAccount();

            // Passing all 7 parameters now including username and password
            Account source = new Account(
                    srcDb.getId(),
                    srcDb.getAccountNumber(),
                    srcDb.getBalance(),
                    srcDb.getAccountType(),
                    srcDb.getCreatedAt(),
                    srcDb.getUsername(),
                    srcDb.getPassword()
            );

            Account dest = new Account(
                    dstDb.getId(),
                    dstDb.getAccountNumber(),
                    dstDb.getBalance(),
                    dstDb.getAccountType(),
                    dstDb.getCreatedAt(),
                    dstDb.getUsername(),
                    dstDb.getPassword()
            );

            return new Transaction(db.getId(), source, dest, db.getAmount(), db.getTransactionType(), db.getDescription(), db.getTimestamp());
        }).collect(Collectors.toList());
    }
}