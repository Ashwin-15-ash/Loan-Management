package com.examly.springapp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody(required = false)Customer customer){
        if(customer == null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(customerService.addCustomer(customer),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers(){
        return new ResponseEntity<>(customerService.getAllCustomers(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer>getCustomerById(@PathVariable Long id){
        return new ResponseEntity<>(customerService.getCustomerById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id,@RequestBody(required = false) Customer customer){
        return new ResponseEntity<>(customerService.updateCustomer(id,customer),HttpStatus.OK);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteCustomer(@PathVariable Long id){

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/page/{page}/{size}")
    
    public ResponseEntity<Map<String,Object>> getCustomersWithPagination(@PathVariable int page,@PathVariable int size){

        return new ResponseEntity<>(customerService.getCustomersWithPagination(page,size),HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getCustomerByEmail(@PathVariable String email){
        Customer customer = customerService.getCustomerByEmail(email);
        if(customer == null){
            return new ResponseEntity<>("Customer not found with email: " + email, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @GetMapping("/creditScore/{creditScore}")
    public ResponseEntity<?> getCustomersByCreditScore(@PathVariable Double creditScore){
        List<Customer> customers = customerService.getCustomersByCreditScore(creditScore);
        if(customers.isEmpty()){
            return new ResponseEntity<>("No customers found with credit score >= " + creditScore, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
}
