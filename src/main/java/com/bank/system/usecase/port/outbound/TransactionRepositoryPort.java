package com.bank.system.usecase.port.outbound;

import com.bank.system.domain.model.Transaction;
import java.util.List;

public interface TransactionRepositoryPort {
    void logTransaction(Transaction transaction);
    List<Transaction> findByAccountId(Long accountId);
}