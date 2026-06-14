package com.nitish.bankingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nitish.bankingsystem.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long>{
	
	boolean existsByEmail(String email);
	
	boolean existsByCustomerNumber(String customerNumber);
	
}
