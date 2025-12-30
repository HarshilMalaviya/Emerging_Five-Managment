package com.emerging_five.managment.controller;

import com.emerging_five.managment.entity.Form;
import com.emerging_five.managment.mapper.FormMapper;
import com.emerging_five.managment.service.FormService;
import com.emerging_five.managment.dto.FormDto;
import com.emerging_five.managment.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/form")
@RequiredArgsConstructor
public class FormController {
    private final FormService formService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<FormDto>> addForm(@RequestBody FormDto form){
        FormDto dto = FormMapper.toDto(formService.saveForm(FormMapper.toEntity(form)));
        return ResponseEntity.ok(
                ApiResponse.<FormDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Form created")
                        .data(dto)
                        .build()
        );
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse<FormDto>> FormDtoById(@PathVariable String id){
        FormDto gf = formService.getFormByIdDto(id);
        return ResponseEntity.ok(
                ApiResponse.<FormDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Form fetched")
                        .data(gf)
                        .build()
        );
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<FormDto>>> getAllForms(){
        List<FormDto> list = FormMapper.toDtoList(formService.getAllFormByUser());
        return ResponseEntity.ok(
                ApiResponse.<List<FormDto>>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Forms fetched")
                        .data(list)
                        .build()
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<FormDto>> updateForm(@PathVariable String id, @RequestBody FormDto form){
        FormDto dto = FormMapper.toDto(formService.editeForm( id,FormMapper.toEntity(form)));
        return ResponseEntity.ok(
                ApiResponse.<FormDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Form updated")

                        .data(dto)
                        .build()
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteForm(@PathVariable String id){
        formService.deleteForm(id);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Form deleted")

                        .data(null)
                        .build()
        );
    }

    

}
