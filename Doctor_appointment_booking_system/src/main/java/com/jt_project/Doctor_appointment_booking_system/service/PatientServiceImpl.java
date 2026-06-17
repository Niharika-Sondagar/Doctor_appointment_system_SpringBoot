package com.jt_project.Doctor_appointment_booking_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jt_project.Doctor_appointment_booking_system.entity.Patient;
import com.jt_project.Doctor_appointment_booking_system.repo.PatientRepo;

@Service
public class PatientServiceImpl implements PatientService {

    private PatientRepo patientRepository;

    @Autowired
    public PatientServiceImpl(PatientRepo patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    @Transactional
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    @Override
    @Transactional
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(Patient patient) {
        patientRepository.save(patient);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }
}