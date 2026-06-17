package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jt_project.Doctor_appointment_booking_system.entity.Schedule;
import com.jt_project.Doctor_appointment_booking_system.repo.ScheduleRepo;
import com.jt_project.Doctor_appointment_booking_system.repo.AppointmentRepo;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleRepo scheduleRepo;

    @Autowired
    private AppointmentRepo appointmentRepo;

    @Override
    @Transactional
    public Schedule save(Schedule schedule) {
        return scheduleRepo.save(schedule);
    }

    @Override
    @Transactional
    public List<Schedule> findAll() {
        return scheduleRepo.findAll();
    }

    @Override
    @Transactional
    public Schedule findById(Long id) {
        return scheduleRepo.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void freeSlot(Long scheduleId) {

        Schedule schedule = scheduleRepo.findById(scheduleId)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));

        // delete appointment linked to schedule
        appointmentRepo.deleteByScheduleId(scheduleId);

        // free slot
        schedule.setBooked(false);
        scheduleRepo.save(schedule);
    }
}