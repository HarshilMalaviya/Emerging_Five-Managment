package com.emerging_five.managment.dto;

import com.emerging_five.managment.entity.AnswerType;
import lombok.Data;
import java.util.List;

@Data
public class QuestionsDto {
    private int id;
    private String lable;
    private String questionName;
    private String description;
    private AnswerType answerType;
    private String validationType;
    private List<String> answers;
    private Boolean required;
}
