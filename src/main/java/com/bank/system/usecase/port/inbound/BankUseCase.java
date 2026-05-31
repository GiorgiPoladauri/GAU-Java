package com.bank.system.usecase.port.inbound;

import com.bank.system.domain.model.Account;
import com.bank.system.domain.model.Transaction;
import java.math.BigDecimal;
import java.util.List;

public interface BankUseCase {
    Account login(String username, String password);
    Account getAccountDetails(String accountNumber);
    List<Transaction> getTransactionHistory(Long accountId);
    void transferFunds(String sourceNumber, String destNumber, BigDecimal amount, String description);
}