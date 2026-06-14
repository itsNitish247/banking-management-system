package com.nitish.bankingsystem.dto;

import java.math.BigDecimal;

import com.nitish.bankingsystem.enums.AccountStatus;
import com.nitish.bankingsystem.enums.AccountType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {

    private Long id;

    private String accountNumber;

    private AccountType accountType;

    private AccountStatus status;

    private BigDecimal balance;

    private Long customerId;
}