package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.customer;
import com.example.demo.repository.customerrepo;

@Service
public class customerservice {
	@Autowired
	customerrepo repo;

	public customer postcustomer(customer c) {
		return repo.save(c);
	}

	public List<customer> getallcustomer() {
		return repo.findAll();
	}
	
	public customer getcustomerById(Long id) {
		return repo.findById(id).orElse(null);
	}
 
	public customer updateCustomer(customer c) {
		return repo.save(c);
	} 
	
	public void deletecustomer(Long id) {
		repo.deleteById(id);
	}
}
