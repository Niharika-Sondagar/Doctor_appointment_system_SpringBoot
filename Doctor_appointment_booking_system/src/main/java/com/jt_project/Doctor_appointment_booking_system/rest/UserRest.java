package com.jt_project.Doctor_appointment_booking_system.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Person;
import com.jt_project.Doctor_appointment_booking_system.repo.PersonRepo;

@RestController
@RequestMapping("/api")
public class UserRest {

    @Autowired
    private PersonRepo personRepo;

    @DeleteMapping("/users/{userId}")
    public String deleteUser(@PathVariable("userId") Long userId) {

        personRepo.deleteById(userId);
        return "User deleted id - " + userId;
    }
}