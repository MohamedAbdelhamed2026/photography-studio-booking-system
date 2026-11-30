package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.*;

@Entity
@Table(name = "person_phone")
public class Person_Phone {

    @EmbeddedId
    private PersonPhoneId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("personId")
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    
 //--------------------------------Setters,Getters & Constractors----------------------------------------------------------------
 
    public Person_Phone() {}

    public Person_Phone(Person person, String phone) {
        this.person = person;
        int pid = (person != null) ? person.getPerson_id() : 0;
        this.id = new PersonPhoneId(pid, phone);
    }

    public PersonPhoneId getId() {
        return id;
    }

    public void setId(PersonPhoneId id) {
        this.id = id;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
        if (person != null) {
            if (this.id == null) {
                this.id = new PersonPhoneId();
            }
            this.id.setPersonId(person.getPerson_id());
        }
    }
}