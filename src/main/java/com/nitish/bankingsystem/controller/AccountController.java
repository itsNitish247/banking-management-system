package com.nitish.bankingsystem.controller;

import com.nitish.bankingsystem.dto.AccountRequest;
import com.nitish.bankingsystem.dto.AccountResponse;
import com.nitish.bankingsystem.service.AccountService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor

@Tag(
	    name = "Account APIs",
	    description = "Account Management Operations"
	)
public class AccountController {
	private final AccountService service;
	@Operation(
		    summary = "Create Account",
		    description = "Creates a bank account for a customer"
		)

    

    @PostMapping
    public ResponseEntity<AccountResponse>
    createAccount(
            @Valid
            @RequestBody
            AccountRequest request) {

        return ResponseEntity.ok(
                service.createAccount(request));
    }
}