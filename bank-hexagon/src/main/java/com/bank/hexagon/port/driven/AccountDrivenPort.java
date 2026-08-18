package com.bank.hexagon.port.driven;

import com.bank.hexagon.domain.dto.AccountDTO;

import java.util.List;
import java.util.UUID;

public interface AccountDrivenPort {
    AccountDTO saveAccount(AccountDTO accountDTO);
    AccountDTO updateAccount(AccountDTO accountDTO);
    List<AccountDTO> findAll();
    AccountDTO findAccountById(UUID id);
    void transferMoney(UUID fromAccountId, UUID toAccountId, Double amount);
    void creditMoney(UUID accountId, Double amount);
    void debitMoney(UUID accountId, Double amount);
    Double getBalance(UUID accountId);
}
