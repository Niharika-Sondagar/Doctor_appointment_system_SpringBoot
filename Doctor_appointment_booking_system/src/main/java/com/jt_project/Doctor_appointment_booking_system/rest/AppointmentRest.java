package com.jt_project.Doctor_appointment_booking_system.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Appointment;
import com.jt_project.Doctor_appointment_booking_system.service.AppointmentService;

@RestController
@RequestMapping("/api")
public class AppointmentRest {

    private AppointmentService appointmentService;

    @Autowired
    public AppointmentRest(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/appointments")
    public List<Appointment> findAll() {
        return appointmentService.findAll();
    }

    @GetMapping("/appointments/{appointmentId}")
    public Appointment getAppointment(@PathVariable("appointmentId") Long id) {

        Appointment appointment = appointmentService.findById(id);

        if (appointment == null) {
            throw new RuntimeException("Appointment not found - " + id);
        }

        return appointment;
    }
    @PostMapping("/appointments")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {

        appointmentService.save(appointment);

        return appointment;
    }

    // UPDATE
    @PutMapping("/appointments")
    public Appointment updateAppointment(@RequestBody Appointment appointment) {

        appointmentService.save(appointment);

        return appointment;
    }

    @DeleteMapping("/appointments/{appointmentId}")
    public String deleteAppointment(@PathVariable("appointmentId") Long appointmentId) {

        appointmentService.deleteById(appointmentId);

        return "Deleted appointment id - " + appointmentId;
    }
}