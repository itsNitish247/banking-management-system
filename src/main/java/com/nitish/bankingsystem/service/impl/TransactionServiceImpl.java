package com.nitish.bankingsystem.service.impl;

import org.springframework.stereotype.Service;

import com.nitish.bankingsystem.dto.DepositRequest;
import com.nitish.bankingsystem.dto.TransactionResponse;
import com.nitish.bankingsystem.dto.TransferRequest;
import com.nitish.bankingsystem.dto.WithdrawRequest;
import com.nitish.bankingsystem.entity.Account;
import com.nitish.bankingsystem.entity.Transaction;
import com.nitish.bankingsystem.enums.TransactionStatus;
import com.nitish.bankingsystem.enums.TransactionType;
import com.nitish.bankingsystem.exception.InsufficientBalanceException;
import com.nitish.bankingsystem.exception.ResourceNotFoundException;
import com.nitish.bankingsystem.mapper.TransactionMapper;
import com.nitish.bankingsystem.repository.AccountRepository;
import com.nitish.bankingsystem.repository.TransactionRepository;
import com.nitish.bankingsystem.service.TransactionService;
import com.nitish.bankingsystem.util.TransactionReferenceGenerator;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;

	@Override
	public TransactionResponse deposit(DepositRequest request) {
		Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
				.orElseThrow(() -> new ResourceNotFoundException("Account not found"));

		account.setBalance(account.getBalance().add(request.getAmount()));

		accountRepository.save(account);

		Transaction transaction = Transaction.builder().transactionType(TransactionType.DEPOSIT)
				.status(TransactionStatus.SUCCESS).amount(request.getAmount()).toAccount(account)
				.remarks("Cash Deposit").build();

		transaction = transactionRepository.save(transaction);

		transaction.setReferenceNumber(TransactionReferenceGenerator.generate(transaction.getId()));
		transaction = transactionRepository.save(transaction);
		return TransactionMapper.toResponse(transaction);
	}

	@Override
	public TransactionResponse withdraw(WithdrawRequest request) {
		Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
				.orElseThrow(() -> new ResourceNotFoundException("Account not found"));

		if (account.getBalance().compareTo(request.getAmount()) < 0) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		account.setBalance(account.getBalance().subtract(request.getAmount()));

		accountRepository.save(account);

		Transaction transaction = Transaction.builder().transactionType(TransactionType.WITHDRAW)
				.status(TransactionStatus.SUCCESS).amount(request.getAmount()).fromAccount(account)
				.remarks("Cash Withdrawl").build();

		transaction = transactionRepository.save(transaction);
		transaction.setReferenceNumber(TransactionReferenceGenerator.generate(transaction.getId()));
		transaction = transactionRepository.save(transaction);

		return TransactionResponse.builder().referenceNumber(transaction.getReferenceNumber())
				.transactionType(transaction.getTransactionType()).status(transaction.getStatus())
				.amount(transaction.getAmount()).accountNumber(account.getAccountNumber())

				.build();
	}

	@Override
	public TransactionResponse transfer(TransferRequest request) {
		Account fromAccount =
	            accountRepository
	                    .findByAccountNumber(
	                            request.getFromAccountNumber())
	                    .orElseThrow(
	                            () -> new ResourceNotFoundException(
	                                    "Source account not found"));

	    Account toAccount =
	            accountRepository
	                    .findByAccountNumber(
	                            request.getToAccountNumber())
	                    .orElseThrow(
	                            () -> new ResourceNotFoundException(
	                                    "Destination account not found"));
	    
	    
	    if(fromAccount.getBalance()
	            .compareTo(request.getAmount()) < 0) {

	        throw new InsufficientBalanceException(
	                "Insufficient balance");
	    }
	    
	    if(request.getFromAccountNumber()
	            .equals(request.getToAccountNumber())) {

	        throw new IllegalArgumentException(
	                "Cannot transfer to same account");
	    }

	    fromAccount.setBalance(
	            fromAccount.getBalance()
	                    .subtract(request.getAmount()));

	    toAccount.setBalance(
	            toAccount.getBalance()
	                    .add(request.getAmount()));

	    accountRepository.save(fromAccount);
	    accountRepository.save(toAccount);
	    
	    Transaction transaction =
	            Transaction.builder()
	                    .transactionType(
	                            TransactionType.TRANSFER)
	                    .status(
	                            TransactionStatus.SUCCESS)
	                    .amount(
	                            request.getAmount())
	                    .fromAccount(fromAccount)
	                    .toAccount(toAccount)
	                    .remarks("Fund Transfer")
	                    .build();

	    transaction =
	            transactionRepository.save(transaction);

	    transaction.setReferenceNumber(
	            TransactionReferenceGenerator
	                    .generate(transaction.getId()));

	    transaction =
	            transactionRepository.save(transaction);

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
	                    fromAccount.getAccountNumber())
	            .build();
	    
	    
		
	}

}
