package com.shashank.hospitalManagement;

import com.shashank.hospitalManagement.entity.Patient;
import com.shashank.hospitalManagement.repository.PatientRepository;
import com.shashank.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Test
    public void testPatientRepository() {
       List<Patient> patientList =  patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);

//        Patient patient = patientRepository.findByName("Ethan Walker");
//        System.out.println(patient);

        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1992,03,12));

        for(Patient patient: patientList){
            System.out.println(patient);
        }


    }


}
