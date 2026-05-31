package com.bank.system.infrastructure.database.jpa;

import com.bank.system.infrastructure.database.entity.TransactionDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TransactionJpaRepository extends JpaRepository<TransactionDbEntity, Long> {
    @Query("SELECT t FROM TransactionDbEntity t WHERE t.sourceAccount.id = :accId OR t.destinationAccount.id = :accId ORDER BY t.timestamp DESC")
    List<TransactionDbEntity> findHistoryByAccountId(@Param("accId") Long accId);
}