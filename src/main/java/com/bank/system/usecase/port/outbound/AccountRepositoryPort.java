package com.bank.system.usecase.port.outbound;

import com.bank.system.domain.model.Account;
import java.util.Optional;

public interface AccountRepositoryPort {
    Optional<Account> findByAccountNumber(String accountNumber);
    Optional<Account> findByUsername(String username);
    void save(Account account);
}