package com.jt_project.Doctor_appointment_booking_system.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jt_project.Doctor_appointment_booking_system.entity.Schedule;

import java.util.List;

public interface ScheduleRepo extends JpaRepository<Schedule, Long> {

    List<Schedule> findByDoctorIdAndBookedFalse(Long doctorId);
    void deleteByDoctorId(Long doctorId);
}