package com.jt_project.Doctor_appointment_booking_system.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Doctor;
import com.jt_project.Doctor_appointment_booking_system.service.DoctorService;

@RestController
@RequestMapping("/api")
public class DoctorRest{

    private DoctorService doctorService;

    @Autowired
    public DoctorRest(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/doctors")
    public List<Doctor> findAll() {
        return doctorService.findAll();
    }

    @GetMapping("/doctors/{doctorId}")
    public Doctor getDoctor(@PathVariable("doctorId") Long doctorId) {

        Doctor doctor = doctorService.findById(doctorId);

        if (doctor == null) {
            throw new RuntimeException("Doctor id not found - " + doctorId);
        }

        return doctor;
    }
    
    @PutMapping("/doctors")
    public Doctor updateDoctor(@RequestBody Doctor doctor) {

        doctorService.save(doctor);

        return doctor;
    }

    @DeleteMapping("/doctors/{doctorId}")
    public String deleteDoctor(@PathVariable("doctorId") Long doctorId) {

        Doctor temp = doctorService.findById(doctorId);

        if (temp == null) {
            throw new RuntimeException("Doctor id not found - " + doctorId);
        }

        doctorService.deleteById(doctorId);

        return "Deleted doctor id - " + doctorId;
    }
}