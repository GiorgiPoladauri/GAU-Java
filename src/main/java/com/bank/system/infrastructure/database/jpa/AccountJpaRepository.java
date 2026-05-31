package com.bank.system.infrastructure.database.jpa;

import com.bank.system.infrastructure.database.entity.AccountDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountJpaRepository extends JpaRepository<AccountDbEntity, Long> {
    Optional<AccountDbEntity> findByAccountNumber(String accountNumber);
    Optional<AccountDbEntity> findByUsername(String username);
}