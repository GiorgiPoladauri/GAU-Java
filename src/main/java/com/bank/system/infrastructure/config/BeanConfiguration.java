package com.bank.system.infrastructure.config;

import com.bank.system.usecase.port.inbound.BankUseCase;
import com.bank.system.usecase.port.outbound.AccountRepositoryPort;
import com.bank.system.usecase.port.outbound.TransactionRepositoryPort;
import com.bank.system.usecase.service.BankDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public BankUseCase bankUseCase(AccountRepositoryPort accountPort, TransactionRepositoryPort txPort) {
        return new BankDomainService(accountPort, txPort);
    }
}