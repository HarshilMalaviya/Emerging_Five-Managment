package com.emerging_five.managment.controller;

import com.emerging_five.managment.entity.User;
import com.emerging_five.managment.mapper.UserMapper;
import com.emerging_five.managment.service.UserImpl;
import com.emerging_five.managment.service.UserService;
import com.emerging_five.managment.utility.PasswordUtility;
import com.emerging_five.managment.dto.UserDto;
import com.emerging_five.managment.dto.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final UserImpl userService;

    @PostMapping(
            value = "/addUserWithImage",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponse<UserDto>> addUser(
            @RequestPart("user") UserDto user,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        User created = userService.addUser(UserMapper.toEntity(user), file);
        UserDto dto = UserMapper.toDto(created);
        return ResponseEntity.ok(
                ApiResponse.<UserDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("User created")
                        .data(dto)
                        .build()
        );
    }

    @PostMapping(value = "/editProfilePicture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<UserDto>> editProfilePicture(@RequestPart("file") MultipartFile file) throws IOException {
        UserDto dto = UserMapper.toDto(userService.editProfilePicture(file));
        return ResponseEntity.ok(
                ApiResponse.<UserDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Profile picture updated")
                        .data(dto)
                        .build()
        );
    }


    @PutMapping("/changePassword")
    public ResponseEntity<ApiResponse<String>> changePassword(@RequestBody PasswordUtility changePassword){
        String result = userService.changePassword(changePassword);
        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Password changed")
                        .data(result)
                        .build()
        );
    }

    @PutMapping(value = "/editUser/{id}")
    public ResponseEntity<ApiResponse<UserDto>> editUser(
            @PathVariable("id") int id,
            @RequestPart("user") UserDto user,
            @RequestPart(value = "file", required = false) MultipartFile file,
            @RequestPart(value = "removeProfilePicture",required = false) String removeProfilePicture
    ) throws IOException {
        boolean removeProfilePicture1 = "true".equalsIgnoreCase(removeProfilePicture);
        UserDto dto = UserMapper.toDto(userService.editUser(id, UserMapper.toEntity(user), file,removeProfilePicture1));
        return ResponseEntity.ok(
                ApiResponse.<UserDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("User updated")
                        .data(dto)
                        .build()
        );
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable int id){
        userService.deleteUser(id);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("User deleted")
                        .data(null)
                        .build()
        );
    }

    @GetMapping("/getProfile")
    public ResponseEntity<ApiResponse<UserDto>> getProfile(){
        UserDto dto = UserMapper.toDto(userService.getProfile());
        return ResponseEntity.ok(
                ApiResponse.<UserDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Profile fetched")
                        .data(dto)
                        .build()
        );
    }

    @GetMapping("/getUserByUsernameAndRole")
    public ResponseEntity<ApiResponse<List<UserDto>>> getUserByUsernameAndRole(
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "role", required = false) String role
    ){
        List<UserDto> list = UserMapper.toDtoList(userService.getUserByUsernameAndRole(username, role));
        return ResponseEntity.ok(
                ApiResponse.<List<UserDto>>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Users fetched")
                        .data(list)
                        .build()
        );
    }




}
