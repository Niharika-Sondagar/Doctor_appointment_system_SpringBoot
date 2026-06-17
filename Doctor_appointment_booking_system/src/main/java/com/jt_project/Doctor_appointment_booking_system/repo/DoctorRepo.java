package com.jt_project.Doctor_appointment_booking_system.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.jt_project.Doctor_appointment_booking_system.entity.Doctor;

public interface DoctorRepo extends JpaRepository<Doctor, Long> {

    Doctor findByUsername(String username);

}