package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service
public class LoanService {
    @Autowired
    private LoanRepo loanRepo;
    
    public Loan addLoan(Loan loan) {
        return loanRepo.save(loan);
    }
    
    public List<Loan> getAllLoans() {
        return loanRepo.findAll();
    }
    
    public Loan getLoanById(Long id) {
        return loanRepo.findById(id).orElse(null);
    }
    
    public Loan updateLoan(Long id, Loan loan) {
        loan.setLoanId(id);
        return loanRepo.save(loan);
    }
    
    public List<Loan> getLoansByStatus(String status) {
        return loanRepo.findByStatus(status);
    }
}
