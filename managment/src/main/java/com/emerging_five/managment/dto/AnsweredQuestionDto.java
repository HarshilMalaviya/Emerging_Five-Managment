package com.emerging_five.managment.dto;

import lombok.Data;
import java.util.List;

@Data
public class AnsweredQuestionDto {
    private Long id;
    private String questionName;
    private String description;
    private List<String> answers;
}
