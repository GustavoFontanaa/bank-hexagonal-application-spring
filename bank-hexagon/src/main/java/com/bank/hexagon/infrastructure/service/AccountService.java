package com.bank.hexagon.infrastructure.service;

import com.bank.hexagon.domain.dto.AccountDTO;
import com.bank.hexagon.infrastructure.AccountRepository;
import com.bank.hexagon.port.driver.AccountDriverPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AccountService implements AccountDriverPort {
    private AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDTO saveAccount(AccountDTO accountDTO) {
        return accountRepository.saveAccount(accountDTO);
    }

    @Override
    public AccountDTO updateAccount(AccountDTO accountDTO) {
        AccountDTO account = accountRepository.findAccountById(accountDTO.accountId());

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        return accountRepository.updateAccount(accountDTO);
    }

    @Override
    public List<AccountDTO> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public AccountDTO findAccountById(UUID id) {
        AccountDTO account = accountRepository.findAccountById(id);

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        return accountRepository.findAccountById(id);
    }

    @Override
    public void transferMoney(UUID fromAccountId, UUID toAccountId, Double amount) {
        accountRepository.transferMoney(fromAccountId, toAccountId, amount);

    }

    @Override
    public void creditMoney(UUID accountId, Double amount) {
        accountRepository.creditMoney(accountId, amount);
    }

    @Override
    public void debitMoney(UUID accountId, Double amount) {
        accountRepository.debitMoney(accountId, amount);
    }

    @Override
    public Double getBalance(UUID accountId) {
        return accountRepository.getBalance(accountId);
    }
}
