package com.nitish.bankingsystem.service;

import com.nitish.bankingsystem.dto.AccountRequest;
import com.nitish.bankingsystem.dto.AccountResponse;

public interface AccountService {
	AccountResponse createAccount(AccountRequest request);
	
}
