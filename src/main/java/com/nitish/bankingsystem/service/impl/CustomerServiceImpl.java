package com.nitish.bankingsystem.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nitish.bankingsystem.dto.CustomerRequest;
import com.nitish.bankingsystem.dto.CustomerResponse;
import com.nitish.bankingsystem.entity.Customer;
import com.nitish.bankingsystem.mapper.CustomerMapper;
import com.nitish.bankingsystem.repository.CustomerRepository;
import com.nitish.bankingsystem.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	private final CustomerRepository customerRepository;
	
	 CustomerServiceImpl(CustomerRepository customerRepository) {
		 this.customerRepository = customerRepository;
	}

	@Override
	public Customer createCustomer(CustomerRequest request) {
		
		if(customerRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		Customer customer = Customer.builder()
				.customerNumber(UUID.randomUUID().toString())
				.firstName(request.getFirstName())
				
				.lastName(request.getLastName())
				.email(request.getEmail())
				.phone(request.getPhone())
				.address(request.getAddress())
				.build();
		
		return customerRepository.save(customer);
	}
	
	@Override
	public List<CustomerResponse> getAllCustomers() {

	    return customerRepository.findAll()
	            .stream()
	            .map(CustomerMapper::toResponse)
	            .toList();
	}

}
