package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;
import com.jt_project.Doctor_appointment_booking_system.entity.Appointment;

public interface AppointmentService {

    public List<Appointment> findAll();

    public Appointment findById(Long id);

    public void save(Appointment appointment);

    public void deleteById(Long id);
}