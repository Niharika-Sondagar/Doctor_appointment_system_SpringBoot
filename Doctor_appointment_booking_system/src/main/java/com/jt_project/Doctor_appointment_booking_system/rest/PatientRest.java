package com.jt_project.Doctor_appointment_booking_system.rest;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Patient;
import com.jt_project.Doctor_appointment_booking_system.service.PatientService;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api")
public class PatientRest{

    private PatientService patientService;

    @Autowired
    public PatientRest(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/patients")
    public List<Patient> findAll() {
        return patientService.findAll();
    }

    @GetMapping("/patients/{patientId}")
    public Patient getPatient(@PathVariable("patientId") Long patientId) {

        Patient patient = patientService.findById(patientId);

        if (patient == null) {
            throw new RuntimeException("Patient id not found - " + patientId);
        }

        return patient;
    }
    @PutMapping("/patients")
    public Patient updatePatient(@RequestBody Patient patient) {

        patientService.save(patient);

        return patient;
    }

    @DeleteMapping("/patients/{patientId}")
    public String deletePatient(@PathVariable("patientId") Long patientId,
                                Authentication authentication) {

        Patient patient = patientService.findById(patientId);

        if (patient == null) {
            throw new RuntimeException("Patient id not found - " + patientId);
        }

        String loggedUsername = authentication.getName();

        // if logged user is ADMIN -> allow
        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        // if logged user is same patient -> allow
        boolean isSameUser = patient.getUsername().equals(loggedUsername);

        if (!isAdmin && !isSameUser) {
            throw new RuntimeException("You are not allowed to delete this patient");
        }

        patientService.deleteById(patientId);

        return "Deleted patient id - " + patientId;
    }
}