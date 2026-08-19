package com.bank.mysqladapter.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Entity
@Table(name = "account")
public class AccountEntity {
    @Id
    private UUID accountId;
    @NotNull(message = "bank must not be null")
    private String bank;
    @NotNull(message = "branch must not be null")
    private String branch;
    @NotNull(message = "account number must not be null")
    private String accountNumber;
    private Double balance;
    @NotNull(message = "account holder id must not be null")
    @Column(name = "account_holder_id")
    private UUID accountHolderId;
    @NotNull(message = "limits must not be null")
    @Column(name = "account_limit")
    private String accountLimit;
    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    public UUID getAccountId() {
        return accountId;
    }

    public String getBank() {
        return bank;
    }

    public String getBranch() {
        return branch;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public UUID getAccountHolderId() {
        return accountHolderId;
    }

    public String getAccountLimit() {
        return accountLimit;
    }

    public boolean isActive() {
        return active;
    }

    public void setAccountId(UUID accountId) {
        this.accountId = accountId;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public void setAccountHolderId(UUID accountHolderId) {
        this.accountHolderId = accountHolderId;
    }

    public void setAccountLimit(String accountLimit) {
        this.accountLimit = accountLimit;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
