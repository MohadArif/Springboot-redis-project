package com.example.redisproject.controller;

import com.example.redisproject.entity.Customer;
import com.example.redisproject.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("customer/")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer){
        Customer customer1 = customerService.createCustomer(customer);
        return new ResponseEntity<>(customer1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> findAllCustomer(){
        List<Customer> allCustomer = customerService.findAllCustomer();
        return new ResponseEntity<>(allCustomer,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> findById(@PathVariable Long id){
        Customer customerById = customerService.findCustomerById(id);
        return new ResponseEntity<>(customerById,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomerById(@PathVariable Long id){
        customerService.deleteCustomerById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomerById(@PathVariable Long id,@RequestBody Customer customer){
        Customer updatedCustomer = customerService.updateCustomerById(id, customer);
        return new ResponseEntity<>(updatedCustomer,HttpStatus.OK);
    }
}
