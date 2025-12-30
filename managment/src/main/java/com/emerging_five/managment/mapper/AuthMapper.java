package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.LoginRequestDto;
import com.emerging_five.managment.entity.User;

public final class AuthMapper {
    private AuthMapper() {}

    public static User toUser(LoginRequestDto dto) {
        if (dto == null) return null;
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }
}
