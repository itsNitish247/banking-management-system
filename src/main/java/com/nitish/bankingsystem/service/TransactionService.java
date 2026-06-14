package com.nitish.bankingsystem.service;

import com.nitish.bankingsystem.dto.DepositRequest;
import com.nitish.bankingsystem.dto.TransactionResponse;
import com.nitish.bankingsystem.dto.TransferRequest;
import com.nitish.bankingsystem.dto.WithdrawRequest;

public interface TransactionService {

	TransactionResponse deposit(DepositRequest request);

	TransactionResponse withdraw(WithdrawRequest request);

	TransactionResponse transfer(TransferRequest request);
}
