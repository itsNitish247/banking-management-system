
package com.nitish.bankingsystem.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nitish.bankingsystem.dto.DepositRequest;
import com.nitish.bankingsystem.dto.TransactionResponse;
import com.nitish.bankingsystem.dto.TransferRequest;
import com.nitish.bankingsystem.dto.WithdrawRequest;
import com.nitish.bankingsystem.service.TransactionService;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponse>
    deposit(
            @Valid
            @RequestBody
            DepositRequest request) {

        return ResponseEntity.ok(
                service.deposit(request));
    }
    
    
    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponse>
    withdraw(
            @Valid
            @RequestBody
            WithdrawRequest request) {

        return ResponseEntity.ok(
                service.withdraw(request));
    }
    
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse>
    transfer(
            @Valid
            @RequestBody
            TransferRequest request) {

        return ResponseEntity.ok(
                service.transfer(request));
    }
}