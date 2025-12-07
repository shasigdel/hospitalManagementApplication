package com.shashank.hospitalManagement.controller;

import com.shashank.hospitalManagement.dto.DoctorResponseDto;
import com.shashank.hospitalManagement.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class HospitalController {

    private final DoctorService doctorService;

    @GetMapping("/doctors")
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors(@RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
                                                                 @RequestParam(value = "size", defaultValue = "10") Integer pageSize) {
        return ResponseEntity.ok(doctorService.getAllDoctors(pageNumber,pageSize));
    }
}