package com.jt_project.Doctor_appointment_booking_system.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Patient extends Person {

    private Integer age;
    private String gender;
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appointment> appointments;
    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}