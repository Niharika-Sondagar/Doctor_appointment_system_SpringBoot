package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;
import com.jt_project.Doctor_appointment_booking_system.entity.Patient;

public interface PatientService {

    public List<Patient> findAll();

    public Patient findById(Long id);

    public void save(Patient patient);

    public void deleteById(Long id);
}