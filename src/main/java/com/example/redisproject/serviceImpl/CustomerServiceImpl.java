package com.example.redisproject.serviceImpl;

import com.example.redisproject.entity.Customer;
import com.example.redisproject.exception.CustomerNotFoundException;
import com.example.redisproject.repository.CustomerRepository;
import com.example.redisproject.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;


    @Override
    @CacheEvict(value = "customer",allEntries = true)
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    @Cacheable(value = "customer")
    public List<Customer> findAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    @Cacheable(value = "customer",key = "#Id")
    public Customer findCustomerById(Long Id) {
        return customerRepository.findById(Id).orElseThrow(
                ()-> new CustomerNotFoundException("customer not found!!")
        );
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "customer",key = "#Id"),
            @CacheEvict(value = "customer", allEntries = true)
    })
    public void deleteCustomerById(Long Id) {
       customerRepository.deleteById(Id);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "customer", key = "#id"),
            @CacheEvict(value = "customer", allEntries = true)
    })
    public Customer updateCustomerById(Long id, Customer customer) {
        Customer existingCustomer = customerRepository.findById(id).orElseThrow(
                () -> new CustomerNotFoundException("customer not found!!")
        );
        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setAge(customer.getAge());
        existingCustomer.setCity(customer.getCity());
        return customerRepository.save(existingCustomer);
    }
}
