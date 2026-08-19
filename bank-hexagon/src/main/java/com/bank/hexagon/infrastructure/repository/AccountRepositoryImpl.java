package com.bank.hexagon.infrastructure.repository;

import com.bank.hexagon.domain.dto.AccountDTO;
import com.bank.hexagon.infrastructure.AccountRepository;
import com.bank.hexagon.port.driven.AccountDrivenPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class AccountRepositoryImpl implements AccountRepository {
    private final AccountDrivenPort accountDrivenPort;

    public AccountRepositoryImpl(AccountDrivenPort accountDrivenPort) {
        this.accountDrivenPort = accountDrivenPort;
    }

    @Override
    public AccountDTO saveAccount(AccountDTO accountDTO) {
        return accountDrivenPort.saveAccount(accountDTO);
    }

    @Override
    public AccountDTO updateAccount(AccountDTO accountDTO) {
        AccountDTO account = accountDrivenPort.findAccountById(accountDTO.accountId());

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        return accountDrivenPort.updateAccount(accountDTO);
    }

    @Override
    public List<AccountDTO> findAll() {
        return accountDrivenPort.findAll();
    }

    @Override
    public AccountDTO findAccountById(UUID id) {
        AccountDTO account = accountDrivenPort.findAccountById(id);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        return account;
    }

    @Override
    public void transferMoney(UUID fromAccountId, UUID toAccountId, Double amount) {
        accountDrivenPort.transferMoney(fromAccountId, toAccountId, amount);
    }

    @Override
    public void creditMoney(UUID accountId, Double amount) {
        accountDrivenPort.creditMoney(accountId, amount);
    }

    @Override
    public void debitMoney(UUID accountId, Double amount) {
        accountDrivenPort.debitMoney(accountId, amount);
    }

    @Override
    public Double getBalance(UUID accountId) {
        return accountDrivenPort.getBalance(accountId);
    }
}
