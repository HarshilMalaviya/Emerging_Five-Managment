package com.emerging_five.managment.entity;

import lombok.Data;

@Data
public class AuthenticationResponse {
    private String token ;

    public AuthenticationResponse(String token) {
        this.token = token;
    }
}
