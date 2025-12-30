package com.emerging_five.managment.dto;

import com.emerging_five.managment.entity.Gender;
import com.emerging_five.managment.entity.IsActive;
import com.emerging_five.managment.entity.Role;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
public class UserDto {
    private int id;
    private String firstname;
    private String lastname;
    private String username;
    private String password;
    private String email;
    private Integer contactNo;
    private Role role;
    private Gender gender;
    private LocalDate validFrom;
    private LocalDate validTo;
    private IsActive isActive;
    private String language;
    private String description;
    private String profilePicture;
}
