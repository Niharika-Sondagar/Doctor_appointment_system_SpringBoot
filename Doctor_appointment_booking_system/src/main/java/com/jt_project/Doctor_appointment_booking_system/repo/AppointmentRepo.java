package com.jt_project.Doctor_appointment_booking_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jt_project.Doctor_appointment_booking_system.entity.Appointment;

import java.util.List;
public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorId(Long doctorId);

    List<Appointment> findByPatientId(Long patientId);

    void deleteByScheduleId(Long scheduleId);   
    
    void deleteByDoctorId(Long doctorId);
}