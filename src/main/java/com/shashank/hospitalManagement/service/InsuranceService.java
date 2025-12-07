package com.shashank.hospitalManagement.service;

import com.shashank.hospitalManagement.entity.Appointment;
import com.shashank.hospitalManagement.entity.Doctor;
import com.shashank.hospitalManagement.entity.Insurance;
import com.shashank.hospitalManagement.entity.Patient;
import com.shashank.hospitalManagement.repository.InsuranceRepository;
import com.shashank.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found with id: " + patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // bidirectional consistency

        return patient;
    }

    @Transactional
    public Patient dissaccociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow();

        patient.setInsurance(null);
        return patient;
    }


    @Transactional
    public Patient changeInsuranceForPatient(Long patientId, Insurance insurance){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        return patient;
    }

}
