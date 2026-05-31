package com.bank.system.infrastructure.database.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
public class TransactionDbEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "source_account_id")
    private AccountDbEntity sourceAccount;

    @ManyToOne
    @JoinColumn(name = "destination_account_id")
    private AccountDbEntity destinationAccount;

    private BigDecimal amount;
    private String transactionType;
    private String description;
    private LocalDateTime timestamp = LocalDateTime.now();
}