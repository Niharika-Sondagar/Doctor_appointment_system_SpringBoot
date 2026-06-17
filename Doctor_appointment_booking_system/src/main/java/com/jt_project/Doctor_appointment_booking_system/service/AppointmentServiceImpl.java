package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jt_project.Doctor_appointment_booking_system.entity.Appointment;
import com.jt_project.Doctor_appointment_booking_system.entity.Schedule;
import com.jt_project.Doctor_appointment_booking_system.repo.AppointmentRepo;
import com.jt_project.Doctor_appointment_booking_system.repo.ScheduleRepo;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private AppointmentRepo appointmentRepository;

    @Autowired
    private ScheduleRepo scheduleRepo;  

    @Autowired
    public AppointmentServiceImpl(AppointmentRepo appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    @Transactional
    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    @Override
    @Transactional
    public Appointment findById(Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(Appointment appointment) {

        // NEW booking
        if (appointment.getId() == null || appointment.getId() == 0) {

            Schedule schedule = appointment.getSchedule();

            if (schedule == null) {
                throw new RuntimeException("Schedule required");
            }

            Schedule dbSchedule = scheduleRepo.findById(schedule.getId())
                    .orElseThrow(() -> new RuntimeException("Schedule not found"));

            if (dbSchedule.isBooked()) {
                throw new RuntimeException("Slot already booked");
            }

            // mark schedule booked
            dbSchedule.setBooked(true);
            scheduleRepo.save(dbSchedule);

            appointment.setSchedule(dbSchedule);
            appointment.setDoctor(dbSchedule.getDoctor());
            appointment.setStatus("BOOKED");
            appointment.setAppointmentDate(new java.util.Date());

            appointmentRepository.save(appointment);
            return;
        }

        // UPDATE
        Appointment existing = appointmentRepository.findById(appointment.getId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        existing.setStatus(appointment.getStatus());
        existing.setAppointmentDate(appointment.getAppointmentDate());

        appointmentRepository.save(existing);
    }
    @Override
    @Transactional
    public void deleteById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // free schedule
        Schedule schedule = appointment.getSchedule();
        if (schedule != null) {
            schedule.setBooked(false);
            scheduleRepo.save(schedule);
        }

        // delete appointment
        appointmentRepository.deleteById(id);
    }
}