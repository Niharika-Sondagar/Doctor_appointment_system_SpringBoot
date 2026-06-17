package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jt_project.Doctor_appointment_booking_system.entity.Doctor;
import com.jt_project.Doctor_appointment_booking_system.repo.DoctorRepo;
import com.jt_project.Doctor_appointment_booking_system.repo.AppointmentRepo;
import com.jt_project.Doctor_appointment_booking_system.repo.ScheduleRepo;


@Service
public class DoctorServiceImpl implements DoctorService {

    private DoctorRepo doctorRepository;
    @Autowired
    private AppointmentRepo appointmentRepo;

    @Autowired
    private ScheduleRepo scheduleRepo;

    @Autowired
    public DoctorServiceImpl(DoctorRepo doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    @Transactional
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    @Override
    @Transactional
    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(Doctor doctor) {
        doctorRepository.save(doctor);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        // delete doctor's appointments
        appointmentRepo.deleteByDoctorId(id);

        // delete doctor's schedules
        scheduleRepo.deleteByDoctorId(id);

        // delete doctor
        doctorRepository.deleteById(id);
    }
}