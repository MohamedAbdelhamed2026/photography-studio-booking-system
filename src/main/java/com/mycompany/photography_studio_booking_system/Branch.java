package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;

@Entity
@Table(name = "branch")
public class Branch {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "branch_id")
    private int branch_id;
    
    @Column(name = "phone", unique = true, length = 20)
    private String phone;
    
    @Column(name = "governorate", length = 50)
    private String governorate;
    
    @Column(name = "city", length = 50)
    private String city;
    
    @Column(name = "street", length = 100)
    private String street;

        
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
    public Branch(String phone, String governorate, String city, String street) {
        
        this.phone = phone;
        this.governorate = governorate;
        this.city = city;
        this.street = street;
    }

    public Branch(){}

    public int getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(int branch_id) {
        this.branch_id = branch_id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGovernorate() {
        return governorate;
    }

    public void setGovernorate(String governate) {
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
    
    
    
}
