package com.examly.springapp.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepo customerRepo;

    public Customer addCustomer(Customer customer){
        return customerRepo.save(customer);
    }
    
    public List<Customer> getAllCustomers(){
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id){
        return customerRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(Long id, Customer customer){
        customer.setCustomerId(id);
        return customerRepo.save(customer);
    }

    public Map<String, Object> getCustomersWithPagination(int page, int size){
        if (page < 0) {
            throw new IllegalArgumentException("Page number must be non-negative");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Page size must be positive");
        }
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Customer> customerPage = customerRepo.findAll(pageable);
        
        Map<String, Object> response = new HashMap<>();
        response.put("content", customerPage.getContent());
        response.put("totalElements", customerPage.getTotalElements());
        response.put("totalPages", customerPage.getTotalPages());
        
        Map<String, Object> pageableInfo = new HashMap<>();
        
        pageableInfo.put("pageNumber", customerPage.getNumber());
        pageableInfo.put("pageSize", customerPage.getSize());
        
        Map<String, Object> sortInfo = new HashMap<>();
        sortInfo.put("sorted", customerPage.getSort().isSorted());
        pageableInfo.put("sort", sortInfo);
        
        response.put("pageable", pageableInfo);
        
        return response;
    }

    public Customer getCustomerByEmail(String email){
        return customerRepo.findByEmail(email).orElse(null);
    }

    public List<Customer> getCustomersByCreditScore(Double creditScore){
        return customerRepo.findByCreditScoreGreaterThanEqual(creditScore);
    }
}
