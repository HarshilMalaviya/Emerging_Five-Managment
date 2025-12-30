package com.emerging_five.managment.controller;

import com.emerging_five.managment.entity.AuthenticationResponse;
import com.emerging_five.managment.entity.User;
import com.emerging_five.managment.dto.LoginRequestDto;
import com.emerging_five.managment.dto.ApiResponse;
import com.emerging_five.managment.service.AuthenticationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@AllArgsConstructor
@RestController
public class AuthController {
    private final AuthenticationService authService;
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> register(@RequestBody User request){
        AuthenticationResponse resp = authService.register(request);
        return ResponseEntity.ok(ApiResponse.<AuthenticationResponse>builder()
                .timestamp(Instant.now())
                .status(200)
                .success(true)
                .message("Register successful")
                .data(resp)
                .build());
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(@RequestBody LoginRequestDto request){
        return ResponseEntity.ok(ApiResponse.<AuthenticationResponse>builder()
                .timestamp(Instant.now())
                .status(200)
                .success(true)
                .message("Register successful")
                .data(authService.authenticate(request))
                .build());
    }


}
