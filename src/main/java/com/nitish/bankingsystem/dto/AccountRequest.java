package com.nitish.bankingsystem.dto;

import java.math.BigDecimal;

import com.nitish.bankingsystem.enums.AccountType;

import lombok.Data;

@Data
public class AccountRequest {

    private Long customerId;

    private AccountType accountType;

    private BigDecimal initialDeposit;
}