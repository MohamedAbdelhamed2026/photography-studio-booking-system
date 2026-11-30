package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;


@Entity
@Table(name = "booking")
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private int booking_id;
    
    @Column(name = "start_time")
    private LocalDateTime start_time;
    
    @Column(name = "end_time")
    private LocalDateTime end_time;
    
    @Column(name = "event_date")
    private LocalDate event_date;
    
    @Column(name = "booking_date")
    private LocalDate booking_date;
    
    @Column(name = "status", length = 50)
    private String status;
    
    @Column(name = "governorate",length = 50)
    private String governorate;
    
    @Column(name = "city",length = 50)
    private String city;
        
    @Column(name = "street",length = 50)
    private String street;
    
  //--------------------------------RELATION--------------------------------------------------------------------------------------
   
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "package_id")
    private Packages pack;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;
    
     @ManyToMany(mappedBy = "assignedBookings")
    private Set<Employee> assignedEmployees = new HashSet<>();
    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
    public Booking(){}

    public Booking(LocalDateTime start_time, LocalDateTime end_time, 
                   LocalDate event_date, LocalDate booking_date, String status, String governorate,  
                   String city, String street, Client client, Packages pack, Branch branch) {
       
        this.start_time = start_time;
        this.end_time = end_time;
        this.event_date = event_date;
        this.booking_date = booking_date;
        this.status = status;
        this.governorate = governorate;
        this.city = city;
        this.street = street;
        this.client = client;
        this.pack = pack;
        this.branch = branch;
    }

    public int getBooking_id() {
        return booking_id;
    }

    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }

    public LocalDateTime getStart_time() {
        return start_time;
    }

    public void setStart_time(LocalDateTime start_time) {
        this.start_time = start_time;
    }

    public LocalDateTime getEnd_time() {
        return end_time;
    }

    public void setEnd_time(LocalDateTime end_time) {
        this.end_time = end_time;
    }

    public LocalDate getEvent_date() {
        return event_date;
    }

    public void setEvent_date(LocalDate event_date) {
        this.event_date = event_date;
    }

    public LocalDate getBooking_date() {
        return booking_date;
    }

    public void setBooking_date(LocalDate booking_date) {
        this.booking_date = booking_date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGovernorate() {
        return governorate;
    }

    public void setGovernorate(String governorate) {
        this.governorate = governorate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Packages getPack() {
        return pack;
    }

    public void setPack(Packages pack) {
        this.pack = pack;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }
    
 //--------------------SETTERS & GETEERS FOR RALATION----------------------------------------   
    public Set<Employee> getAssignedEmployees() {
        return assignedEmployees;
    }

    public void setAssignedEmployees(Set<Employee> assignedEmployees) {
        this.assignedEmployees = assignedEmployees;
    }
    
}
