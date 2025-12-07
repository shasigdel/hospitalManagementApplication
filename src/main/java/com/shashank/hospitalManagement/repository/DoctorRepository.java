package com.shashank.hospitalManagement.repository;

import com.shashank.hospitalManagement.entity.Doctor;
import com.shashank.hospitalManagement.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    @Query(value = "select * from doctor", nativeQuery = true)
    Page<Doctor> findAllDoctors(Pageable pageable);
}