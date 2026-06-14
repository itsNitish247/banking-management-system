package com.nitish.bankingsystem.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DepositRequest {

    @NotNull
    private String accountNumber;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;
}