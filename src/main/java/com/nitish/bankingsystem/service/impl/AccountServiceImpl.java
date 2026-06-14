package com.nitish.bankingsystem.service.impl;

import org.springframework.stereotype.Service;

import com.nitish.bankingsystem.dto.AccountRequest;
import com.nitish.bankingsystem.dto.AccountResponse;
import com.nitish.bankingsystem.entity.Account;
import com.nitish.bankingsystem.entity.Customer;
import com.nitish.bankingsystem.enums.AccountStatus;
import com.nitish.bankingsystem.exception.ResourceNotFoundException;
import com.nitish.bankingsystem.mapper.AccountMapper;
import com.nitish.bankingsystem.repository.AccountRepository;
import com.nitish.bankingsystem.repository.CustomerRepository;
import com.nitish.bankingsystem.service.AccountService;
import com.nitish.bankingsystem.util.AccountNumberGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;

	private final CustomerRepository customerRepository;

	@Override
	public AccountResponse createAccount(AccountRequest request) {
Customer customer= customerRepository.findById(
		request.getCustomerId())
.orElseThrow(() ->
new ResourceNotFoundException(
        "Customer not found"));

Account account= Account.builder()
.accountType(request.getAccountType())
.status(AccountStatus.ACTIVE)
.balance(request.getInitialDeposit())
.customer(customer)
.build();

account = accountRepository.save(account);

account.setAccountNumber(AccountNumberGenerator.generate(account.getId()));

account=accountRepository.save(account);
return AccountMapper.toResponse(account);
	}

}
