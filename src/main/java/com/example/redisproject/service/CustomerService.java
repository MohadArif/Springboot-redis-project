package com.example.redisproject.service;

import com.example.redisproject.entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(Customer customer);
    List<Customer> findAllCustomer();
    Customer findCustomerById(Long Id);
    void deleteCustomerById(Long Id);
    Customer updateCustomerById(Long id,Customer customer);
}
