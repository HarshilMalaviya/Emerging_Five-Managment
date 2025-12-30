package com.emerging_five.managment.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class FilledFormDto {
    private int id;
    private String formId;
    private String formTitle;
    private String description;
    private String createdBy;
    private LocalDate completedDate;
    private List<AnsweredQuestionDto> answeredQuestions;
}
