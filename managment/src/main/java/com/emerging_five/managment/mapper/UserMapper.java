package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.UserDto;
import com.emerging_five.managment.entity.User;
import java.util.ArrayList;
import java.util.List;

public final class UserMapper {

    private UserMapper() {}

    public static UserDto toDto(User entity) {
        if (entity == null) return null;
        UserDto dto = new UserDto();
        dto.setId(entity.getId());
        dto.setFirstname(entity.getFirstname());
        dto.setLastname(entity.getLastname());
        dto.setRole(entity.getRole());
        // entity.getUsername() returns email due to UserDetails override; use getDbUsername() for the actual username field
        dto.setUsername(entity.getDbUsername());
        dto.setPassword(null); // do not expose password
        dto.setEmail(entity.getEmail());
        dto.setContactNo(entity.getContactNo());
        dto.setGender(entity.getGender());
        dto.setValidFrom(entity.getValidFrom());
        dto.setValidTo(entity.getValidTo());
        dto.setIsActive(entity.getIsActive());
        dto.setLanguage(entity.getLanguage());
        dto.setDescription(entity.getDescription());
        dto.setProfilePicture(entity.getProfilePicture());
        return dto;
    }

    public static User toEntity(UserDto dto) {
        if (dto == null) return null;
        User entity = new User();
        entity.setId(dto.getId());
        entity.setFirstname(dto.getFirstname());
        entity.setLastname(dto.getLastname());
        entity.setUsername(dto.getUsername());
        entity.setPassword(dto.getPassword());
        entity.setEmail(dto.getEmail());
        entity.setRole(dto.getRole());
        entity.setContactNo(dto.getContactNo());
        entity.setGender(dto.getGender());
        entity.setValidFrom(dto.getValidFrom());
        entity.setValidTo(dto.getValidTo());
        entity.setIsActive(dto.getIsActive());
        entity.setLanguage(dto.getLanguage());
        entity.setDescription(dto.getDescription());
        entity.setProfilePicture(dto.getProfilePicture());
        // Not mapping: role, profilePicture, forms, filledForms
        return entity;
    }

    public static List<UserDto> toDtoList(List<User> entities) {
        if (entities == null) return null;
        List<UserDto> list = new ArrayList<>(entities.size());
        for (User u : entities) {
            list.add(toDto(u));
        }
        return list;
    }

    public static List<User> toEntityList(List<UserDto> dtos) {
        if (dtos == null) return null;
        List<User> list = new ArrayList<>(dtos.size());
        for (UserDto dto : dtos) {
            list.add(toEntity(dto));
        }
        return list;
    }
}
