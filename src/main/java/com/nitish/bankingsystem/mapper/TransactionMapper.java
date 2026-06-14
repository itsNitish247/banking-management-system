package com.nitish.bankingsystem.mapper;

import com.nitish.bankingsystem.dto.TransactionResponse;
import com.nitish.bankingsystem.entity.Transaction;

public class TransactionMapper {

    public static TransactionResponse toResponse(
            Transaction transaction) {

        return TransactionResponse.builder()
                .referenceNumber(
                        transaction.getReferenceNumber())
                .transactionType(
                        transaction.getTransactionType())
                .status(
                        transaction.getStatus())
                .amount(
                        transaction.getAmount())
                .accountNumber(
                        transaction.getToAccount()
                                   .getAccountNumber())
                .build();
    }
}