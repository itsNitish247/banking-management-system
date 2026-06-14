package com.nitish.bankingsystem.mapper;

import com.nitish.bankingsystem.dto.CustomerResponse;
import com.nitish.bankingsystem.entity.Customer;

public class CustomerMapper {
	
	public static CustomerResponse toResponse(Customer customer) {
		
		
				 return CustomerResponse.builder()
			                .id(customer.getId())
			                .customerNumber(customer.getCustomerNumber())
			                .firstName(customer.getFirstName())
			                .lastName(customer.getLastName())
			                .email(customer.getEmail())
			                .phone(customer.getPhone())
			                .address(customer.getAddress())
			                .build();
	}

}
