package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Customer;
import com.repo.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    // Get all customers
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Create customer
    public Customer createCustomer(Customer customer) {
        return repository.save(customer);
    }

    // Update customer
    public Customer updateCustomer(Integer id, Customer customer) {
        customer.setId(id);       // VERY IMPORTANT
        return repository.save(customer);
    }

    // Delete customer
    public boolean deleteCustomer(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
