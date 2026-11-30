package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private int person_id;
    
    @Column(name = "birth_date",nullable = false )
    private LocalDate birth_date;
    
    @Column(name = "sex", nullable = false, length = 50)
    private String sex;
    
    @Column(name = "first_name", nullable = false, length = 50)
    private String first_name;
    
    @Column(name = "middle_name", nullable = false, length = 50)
    private String middle_name;
    
    @Column(name = "last_name", nullable = false, length = 50)
    private String last_name;

    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
  
    public int getPerson_id() {
        return person_id;
    }

    public void setPerson_id(int person_id) {
        this.person_id = person_id;
    }

    public LocalDate getBirth_date() {
        return birth_date;
    }

    public void setBirth_date(LocalDate birth_date) {
        this.birth_date = birth_date;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getMiddle_name() {
        return middle_name;
    }

    public void setMiddle_name(String middle_name) {
        this.middle_name = middle_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }
    
    public Person() {}
    
   
    public Person(LocalDate birth_date, String sex, String first_name, String middle_name, String last_name) {
        
        this.birth_date = birth_date;
        this.sex = sex;
        this.first_name = first_name;
        this.middle_name = middle_name;
        this.last_name = last_name;
    }
    
    
    
}
