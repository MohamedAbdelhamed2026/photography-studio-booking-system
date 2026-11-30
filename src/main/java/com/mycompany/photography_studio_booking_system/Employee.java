package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;


@Entity
@Table(name = "employee")
@PrimaryKeyJoinColumn(name = "person_id")
public class Employee extends Person{
    
    @Column(name = "ssn", unique = true, nullable = false, length = 20)
    private String ssn;
    
    @Column(name = "job_title", length = 50)
    private String job_title;
    
    @Column(name = "governorate", length = 50)
    private String governorate;
    
    @Column(name = "city", length = 50)
    private String city;
    
    @Column(name = "street", length = 100)
    private String street;
    
    
 //--------------------------------RELATION--------------------------------------------------------------------------------------    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;
   
    @ManyToMany
    @JoinTable(
        name = "assigned_to",
        joinColumns = @JoinColumn(name = "person_id"),
        inverseJoinColumns = @JoinColumn(name = "booking_id")
    )
    private Set<Booking> assignedBookings = new HashSet<>();
    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public String getJob_title() {
        return job_title;
    }

    public void setJob_title(String job_title) {
        this.job_title = job_title;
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

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Employee() {
        super();
    }
    
    public Employee(LocalDate birth_date, String sex, String first_name, String middle_name, String last_name,
                String ssn, String job_title, String governorate, String city, String street, Branch branch) {
    super(birth_date, sex, first_name, middle_name, last_name);
    this.ssn = ssn;
    this.job_title = job_title;
    this.governorate = governorate;
    this.city = city;
    this.street = street;
    this.branch = branch;
}
    
    public Set<Booking> getAssignedBookings() {
        return assignedBookings;
    }

    public void setAssignedBookings(Set<Booking> assignedBookings) {
        this.assignedBookings = assignedBookings;
    }

    public void assignBooking(Booking booking) {
        this.assignedBookings.add(booking);
        booking.getAssignedEmployees().add(this);
    }
    
}
