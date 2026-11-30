package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;



@Embeddable
class PersonPhoneId implements Serializable {

    @Column(name = "person_id")
    private int personId;

    @Column(name = "phone", length = 20, nullable = false)
    private String phone;
    
//--------------------------------Setters,Getters & Constractors----------------------------------------------------------------

    public PersonPhoneId() {}
    

    public PersonPhoneId(int personId, String phone) {
        this.personId = personId;
        this.phone = phone;
    }

    
    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonPhoneId that)) return false;
        return personId == that.personId && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personId, phone);
    }
}