package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;
import com.jt_project.Doctor_appointment_booking_system.entity.Schedule;

public interface ScheduleService {

    Schedule save(Schedule schedule);

    List<Schedule> findAll();

    Schedule findById(Long id);

    void freeSlot(Long scheduleId);
}