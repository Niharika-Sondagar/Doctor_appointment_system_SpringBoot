package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;
import com.jt_project.Doctor_appointment_booking_system.entity.Doctor;

public interface DoctorService {

    public List<Doctor> findAll();

    public Doctor findById(Long id);

    public void save(Doctor doctor);

    public void deleteById(Long id);
}