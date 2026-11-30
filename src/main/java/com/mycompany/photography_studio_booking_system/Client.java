package com.mycompany.photography_studio_booking_system;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "client")
@PrimaryKeyJoinColumn(name = "person_id")
public class Client extends Person{
    
    
    @Column(name = "registration_date")
    private LocalDate  registration_date;
    
    @Column(name = "email",unique = true, length = 100)
    private String email;
    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
    
    public Client(){super();}

   public Client(LocalDate birth_date, String sex, String first_name, String middle_name, String last_name,
                  LocalDate registration_date, String email) {
        super(birth_date, sex, first_name, middle_name, last_name);
        this.registration_date = registration_date;
        this.email = email;
    }

    public LocalDate getRegistration_date() {
        return registration_date;
    }

    public void setRegistration_date(LocalDate registration_date) {
        this.registration_date = registration_date;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
}
