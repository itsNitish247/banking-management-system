package com.nitish.bankingsystem.dto;

import java.math.BigDecimal;

import com.nitish.bankingsystem.enums.TransactionStatus;
import com.nitish.bankingsystem.enums.TransactionType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionResponse {

    private String referenceNumber;

    private TransactionType transactionType;

    private TransactionStatus status;

    private BigDecimal amount;

    private String accountNumber;
}