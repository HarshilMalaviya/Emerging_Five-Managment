package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.QuestionsDto;
import com.emerging_five.managment.entity.Questions;

import java.util.ArrayList;
import java.util.List;

public final class QuestionsMapper {

    private QuestionsMapper() {}

    public static QuestionsDto toDto(Questions entity) {
        if (entity == null) return null;
        QuestionsDto dto = new QuestionsDto();
        dto.setId(entity.getId());
        dto.setLable(entity.getLable());
        dto.setQuestionName(entity.getQuestionName());
        dto.setDescription(entity.getDescription());
        dto.setAnswerType(entity.getAnswerType());
        dto.setValidationType(entity.getValidationType());
        dto.setAnswers(entity.getAnswers());
        dto.setRequired(entity.getRequired());
        return dto;
    }

    public static Questions toEntity(QuestionsDto dto) {
        if (dto == null) return null;
        Questions entity = new Questions();
        entity.setId(dto.getId());
        entity.setLable(dto.getLable());
        entity.setQuestionName(dto.getQuestionName());
        entity.setDescription(dto.getDescription());
        entity.setAnswerType(dto.getAnswerType());
        entity.setValidationType(dto.getValidationType());
        entity.setAnswers(dto.getAnswers());
        entity.setRequired(dto.getRequired());
        // entity.setForm(...) is intentionally left for the parent Form mapper to set back-reference
        return entity;
    }

    public static List<QuestionsDto> toDtoList(List<Questions> entities) {
        if (entities == null) return null;
        List<QuestionsDto> list = new ArrayList<>(entities.size());
        for (Questions q : entities) {
            list.add(toDto(q));
        }
        return list;
    }

    public static List<Questions> toEntityList(List<QuestionsDto> dtos) {
        if (dtos == null) return null;
        List<Questions> list = new ArrayList<>(dtos.size());
        for (QuestionsDto dto : dtos) {
            list.add(toEntity(dto));
        }
        return list;
    }
}
