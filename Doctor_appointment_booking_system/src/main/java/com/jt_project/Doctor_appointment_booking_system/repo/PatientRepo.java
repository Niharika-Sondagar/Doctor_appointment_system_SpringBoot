package com.jt_project.Doctor_appointment_booking_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jt_project.Doctor_appointment_booking_system.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {

    Patient findByUsername(String username);

}
