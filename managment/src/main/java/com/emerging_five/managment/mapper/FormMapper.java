package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.FormDto;
import com.emerging_five.managment.dto.QuestionsDto;
import com.emerging_five.managment.entity.Form;
import com.emerging_five.managment.entity.Questions;

import java.util.ArrayList;
import java.util.List;

public final class FormMapper {

    private FormMapper() {}

    public static FormDto toDto(Form entity) {
        if (entity == null) return null;
        FormDto dto = new FormDto();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setAliasName(entity.getAliasName());
        dto.setModule(entity.getModule());
        dto.setCharacteristics(entity.getCharacteristics());
        dto.setSubCharacteristics(entity.getSubCharacteristics());
        dto.setReccurence(entity.getReccurence());
        dto.setStartMonth(entity.getStartMonth());
        dto.setCompliancePeriod(entity.getCompliancePeriod());
        dto.setEffectiveDate(entity.getEffectiveDate());
        dto.setText(entity.getText());
        dto.setQuestions(QuestionsMapper.toDtoList(entity.getQuestions()));
        dto.setActive(entity.isActive());
        return dto;
    }

    public static Form toEntity(FormDto dto) {
        if (dto == null) return null;
        Form entity = new Form();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setAliasName(dto.getAliasName());
        entity.setModule(dto.getModule());
        entity.setCharacteristics(dto.getCharacteristics());
        entity.setSubCharacteristics(dto.getSubCharacteristics());
        entity.setReccurence(dto.getReccurence());
        entity.setStartMonth(dto.getStartMonth());
        entity.setCompliancePeriod(dto.getCompliancePeriod());
        entity.setEffectiveDate(dto.getEffectiveDate());
        entity.setText(dto.getText());
        entity.setActive(dto.isActive());
        // map questions with back-reference
        List<QuestionsDto> qDtos = dto.getQuestions();
        if (qDtos != null) {
            List<Questions> qEntities = QuestionsMapper.toEntityList(qDtos);
            if (qEntities != null) {
                for (Questions q : qEntities) {
                    if (q != null) q.setForm(entity);
                }
            }
            entity.setQuestions(qEntities);
        }
        return entity;
    }

    public static List<FormDto> toDtoList(List<Form> entities) {
        if (entities == null) return null;
        List<FormDto> list = new ArrayList<>(entities.size());
        for (Form f : entities) {
            list.add(toDto(f));
        }
        return list;
    }

    public static List<Form> toEntityList(List<FormDto> dtos) {
        if (dtos == null) return null;
        List<Form> list = new ArrayList<>(dtos.size());
        for (FormDto dto : dtos) {
            list.add(toEntity(dto));
        }
        return list;
    }
}
