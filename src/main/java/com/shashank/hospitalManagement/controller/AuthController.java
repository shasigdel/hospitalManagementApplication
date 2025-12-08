package com.shashank.hospitalManagement.controller;

import com.shashank.hospitalManagement.dto.LoginRequestDto;
import com.shashank.hospitalManagement.dto.LoginResponseDto;
import com.shashank.hospitalManagement.dto.SignupResponseDto;
import com.shashank.hospitalManagement.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @GetMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto signupRequestDto){
        return ResponseEntity.ok(authService.singup(signupRequestDto));
    }
}
