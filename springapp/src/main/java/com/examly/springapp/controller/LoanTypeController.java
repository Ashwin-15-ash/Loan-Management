package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.service.LoanTypeService;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {
    @Autowired
    private LoanTypeService loanTypeService;
    
    @PostMapping
    public ResponseEntity<LoanType> createLoanType(@RequestBody LoanType loanType){
        return new ResponseEntity<>(loanTypeService.addLoanType(loanType), HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<LoanType>> getAllLoanTypes(){
        return new ResponseEntity<>(loanTypeService.getAllLoanTypes(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanType> getLoanTypeById(@PathVariable Long id){
        return new ResponseEntity<>(loanTypeService.getLoanTypeById(id), HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<LoanType> updateLoanType(@PathVariable Long id, @RequestBody LoanType loanType){
        return new ResponseEntity<>(loanTypeService.updateLoanType(id, loanType), HttpStatus.OK);
    }
}
