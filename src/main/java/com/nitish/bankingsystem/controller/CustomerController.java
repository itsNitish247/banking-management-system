package com.nitish.bankingsystem.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nitish.bankingsystem.dto.CustomerRequest;
import com.nitish.bankingsystem.dto.CustomerResponse;
import com.nitish.bankingsystem.entity.Customer;
import com.nitish.bankingsystem.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(name = "Customer APIs",
     description = "Customer Management Operations")
public class CustomerController {

    private final CustomerService service;

    @Operation(
            summary = "Create Customer",
            description = "Creates a new customer in the banking system")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Customer created successfully"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request")
    })
    @PostMapping
    public ResponseEntity<Customer> create(
            @Valid @RequestBody CustomerRequest request) {

        return ResponseEntity.ok(
                service.createCustomer(request));
    }
    
    @GetMapping
    public ResponseEntity<List<CustomerResponse>>
    getAllCustomers() {

        return ResponseEntity.ok(
                service.getAllCustomers()
        );
    }
}