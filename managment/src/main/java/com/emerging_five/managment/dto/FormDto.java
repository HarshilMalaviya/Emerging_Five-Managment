package com.emerging_five.managment.dto;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class FormDto {
    private String id;
    private String title;
    private String aliasName;
    private String module;
    private String characteristics;
    private String subCharacteristics;
    private String reccurence;
    private String startMonth;
    private String compliancePeriod;
    private Date effectiveDate;
    private String text;
    private List<QuestionsDto> questions;
    private boolean isActive;
}
