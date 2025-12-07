//package com.shashank.hospitalManagement;
//
//import com.shashank.hospitalManagement.entity.Appointment;
//import com.shashank.hospitalManagement.entity.Insurance;
//import com.shashank.hospitalManagement.entity.Patient;
//import com.shashank.hospitalManagement.repository.InsuranceRepository;
//import com.shashank.hospitalManagement.repository.PatientRepository;
//import com.shashank.hospitalManagement.service.AppointmentService;
//import com.shashank.hospitalManagement.service.InsuranceService;
//import com.shashank.hospitalManagement.service.PatientService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@SpringBootTest
//public class InsuranceTest {
//
//    @Autowired
//    private InsuranceService insuranceService;
//
//    @Autowired
//    private AppointmentService appointmentService;
//    @Autowired
//    private InsuranceRepository insuranceRepository;
//
//    @Autowired
//    private PatientRepository patientRepository;
//
//    @Test
//    public void testInsurance(){
//        Insurance insurance = Insurance.builder()
//                .policyNumber("HDFC_1234")
//                .provider("HDFC")
//                .validUntil(LocalDate.of(2030, 12, 12))
//                .build();
//
//        Insurance newInsurance = Insurance.builder()
//                .policyNumber("CDFC_1234")
//                .provider("CDFC")
//                .validUntil(LocalDate.of(2032,11,1))
//                .build();
//
//        Patient patient = insuranceService.assignInsuranceToPatient(newInsurance, 1L);
//        System.out.println(patient);
//
//        Patient patient2 = insuranceService.assignInsuranceToPatient(insurance, 2L);
////        var newPatient = insuranceService.dissaccociateInsuranceFromPatient(patient.getId());
////        System.out.println(newPatient);
//
////        var newPatient1 = insuranceService.changeInsuranceForPatient(patient.getId(), newInsurance);
//        System.out.println(patient2);
//        System.out.println(patient);
//
//    }
//
//    @Test
//    public void testCreateAppointment(){
//        Appointment appointment = Appointment.builder().appointmentTime(LocalDateTime.of(2025,11,1,14,00,0))
//                .reason("Breathing Heavy").build();
//        var newAppointment = appointmentService.createNewAppointment(appointment, 1L, 2L);
//
//        System.out.println(newAppointment);
//
//        var updatedAppointment = appointmentService.reassignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);
//        System.out.println(updatedAppointment);
//
//    }
//
//    @Test
//    public void testAppointments(){
//        Appointment appointment1 = Appointment.builder().appointmentTime(LocalDateTime.of(2025,11,1,14,00,0))
//                .reason("Breathing Heavy").build();
//        Appointment appointment2 = Appointment.builder().appointmentTime(LocalDateTime.of(2025,11,1,14,00,0))
//                .reason("Nose Bleed").build();
//        Appointment appointment3 = Appointment.builder().appointmentTime(LocalDateTime.of(2025,11,1,14,00,0))
//                .reason("Infection").build();
//
//
//        var firstApp = appointmentService.createNewAppointment(appointment1, 3L, 2L);
//        var secondApp = appointmentService.createNewAppointment(appointment2, 2L, 2L);
//        var thirdApp = appointmentService.createNewAppointment(appointment3, 1L, 2L);
//
//        System.out.println(firstApp);
//        System.out.println(secondApp);
//        System.out.println(thirdApp);
//
//
//        Patient patient = patientRepository.findById(2L).orElseThrow();
//
//        patientRepository.deleteById(patient.getId());
//    }
//
//}
