package com.examly.springapp.model;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Payment {
    
    @Id
    private Long payamentId;
    private Double amount;
    private Date paymentDate;
    
    @ManyToOne(cascade = CascadeType.ALL)
    private Loan loan;
    public Payment() {
    }
    public Long getPayamentId() {
        return payamentId;
    }
    public void setPayamentId(Long payamentId) {
        this.payamentId = payamentId;
    }
    public Double getAmount() {
        return amount;
    }
    public void setAmount(Double amount) {
        this.amount = amount;
    }
    public Date getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
    public Loan getLoan() {
        return loan;
    }
    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    

    
}
