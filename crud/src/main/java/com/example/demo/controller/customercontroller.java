package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.customer;
import com.example.demo.service.customerservice;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class customercontroller {
	@Autowired
	customerservice service;

	@PostMapping("/customer")
	public customer postCustomer(@RequestBody customer c) {
		return service.postcustomer(c);
	}

	@GetMapping("/customers")
	public List<customer> getallCustomer() {
		return service.getallcustomer();
	}

	@GetMapping("/customer/{id}")
	public ResponseEntity<customer> getcustomerById(@PathVariable Long id) {
		customer cus = service.getcustomerById(id);
		if (cus == null)
			return ResponseEntity.notFound().build();
		return ResponseEntity.ok(cus);
	}

	@PutMapping("/customer/{id}")
	public ResponseEntity<customer> updatecustomer(@PathVariable Long id, @RequestBody customer c) {

		customer existingCustomer = service.getcustomerById(id);

		if (existingCustomer == null) {
			return ResponseEntity.notFound().build();
		}

		existingCustomer.setName(c.getName());
		existingCustomer.setEmail(c.getEmail());
		existingCustomer.setPassword(c.getPassword());
		existingCustomer.setPhoneno(c.getPhoneno());
		customer update=service.updateCustomer(existingCustomer);
		return ResponseEntity.ok(update);  
	}
	 
	@DeleteMapping("/customer/{id}")
	public ResponseEntity<?> deletecustomer(@PathVariable Long id){
		customer existingcustomer=service.getcustomerById(id);
		if(existingcustomer==null)
			return ResponseEntity.notFound().build();
		service.deletecustomer(id);
		return ResponseEntity.ok().build(); 
	}
}
