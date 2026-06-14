package com.nitish.bankingsystem.mapper;

import com.nitish.bankingsystem.dto.AccountResponse;
import com.nitish.bankingsystem.entity.Account;

public class AccountMapper {

    public static AccountResponse toResponse(
            Account account) {

        return AccountResponse.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .status(account.getStatus())
                .balance(account.getBalance())
                .customerId(account.getCustomer().getId())
                .build();
    }
}