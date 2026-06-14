package com.nitish.bankingsystem.service;

import java.util.List;

import com.nitish.bankingsystem.dto.CustomerRequest;
import com.nitish.bankingsystem.dto.CustomerResponse;
import com.nitish.bankingsystem.entity.Customer;

public interface CustomerService {
	Customer createCustomer(CustomerRequest request);
	List<CustomerResponse> getAllCustomers();
}
