package com.jt_project.Doctor_appointment_booking_system.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jt_project.Doctor_appointment_booking_system.entity.Schedule;
import com.jt_project.Doctor_appointment_booking_system.repo.ScheduleRepo;
import com.jt_project.Doctor_appointment_booking_system.repo.AppointmentRepo;
import com.jt_project.Doctor_appointment_booking_system.service.ScheduleService;

import org.springframework.transaction.annotation.Transactional;
@RestController
@RequestMapping("/api")
public class ScheduleRest {

    @Autowired
    private ScheduleService scheduleService;

    @PostMapping("/schedules")
    public Schedule addSchedule(@RequestBody Schedule schedule) {
        return scheduleService.save(schedule);
    }

    @GetMapping("/schedules")
    public List<Schedule> getAllSchedules() {
        return scheduleService.findAll();
    }

    @PutMapping("/schedules/{scheduleId}/free")
    public String freeSlot(@PathVariable("scheduleId") Long scheduleId) {

        scheduleService.freeSlot(scheduleId);

        return "Slot freed and appointment removed";
    }
}
