package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "payment")
public class Payment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private int transaction_id;
    
    @Column(name = "amount",precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;
    
    @Column(name = "payment_method", length = 50)
    private String payment_method;
    
    @Column(name = "payment_date")
    private LocalDate payment_date;
 
 //-------------RELATION----------------------------------------------   
   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;
    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------

    public Payment(){}

    public Payment(BigDecimal amount, String payment_method, LocalDate payment_date, Booking booking) {
     
        this.amount = amount;
        this.payment_method = payment_method;
        this.payment_date = payment_date;
        this.booking = booking;
    }

    public int getTransaction_id() {
        return transaction_id;
    }

    public void setTransaction_id(int transaction_id) {
        this.transaction_id = transaction_id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public LocalDate getPayment_date() {
        return payment_date;
    }

    public void setPayment_date(LocalDate payment_date) {
        this.payment_date = payment_date;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    
    
    
}
