package com.emerging_five.managment.controller;

import com.emerging_five.managment.entity.FilledForm;
import com.emerging_five.managment.mapper.FilledFormMapper;
import com.emerging_five.managment.service.FilledFormService;
import com.emerging_five.managment.utility.Formtitle;
import com.emerging_five.managment.dto.FilledFormDto;
import com.emerging_five.managment.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/filled-form")
@RequiredArgsConstructor
public class FilledFormController {
    private final FilledFormService filledFormService;
    @PostMapping("/save-filled-form")
    public ResponseEntity<ApiResponse<FilledFormDto>> saveFilledForm(@RequestBody FilledFormDto filledForm){
        FilledForm saved = filledFormService.saveFilledForm(FilledFormMapper.toEntity(filledForm));
        FilledFormDto dto = FilledFormMapper.toDto(saved);
        return ResponseEntity.ok(
                ApiResponse.<FilledFormDto>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Filled form saved")
                        .data(dto)
                        .build()
        );
    }

    @GetMapping("/completed-forms")
    public ResponseEntity<ApiResponse<List<FilledFormDto>>> completedForms(){
        List<FilledFormDto> list = FilledFormMapper.toDtoList(filledFormService.completeForm());
        return ResponseEntity.ok(
                ApiResponse.<List<FilledFormDto>>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Completed forms fetched")
                        .data(list)
                        .build()
        );
    }

    @GetMapping("/get-form-title")
    public ResponseEntity<ApiResponse<List<Formtitle>>> getFormTitle(){
        List<Formtitle> titles = filledFormService.getAllFormForSearch();
        return ResponseEntity.ok(
                ApiResponse.<List<Formtitle>>builder()
                        .timestamp(Instant.now())
                        .status(200)
                        .success(true)
                        .message("Form titles fetched")
                        .data(titles)
                        .build()
        );
    }
}
