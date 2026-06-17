package com.jt_project.Doctor_appointment_booking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Person;
import com.jt_project.Doctor_appointment_booking_system.entity.Patient;
import com.jt_project.Doctor_appointment_booking_system.entity.Doctor;
import com.jt_project.Doctor_appointment_booking_system.entity.Admin;

import com.jt_project.Doctor_appointment_booking_system.repo.PersonRepo;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private PersonRepo userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register/Patient")
    public Person register(@RequestBody Patient user) {

    	
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    @PostMapping("/register/Doctor")
    public Person register(@RequestBody Doctor user) {

    	
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    @PostMapping("/register/Admin")
    public Person register(@RequestBody Admin user) {

    	
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        return userRepository.save(user);
    }
    
}