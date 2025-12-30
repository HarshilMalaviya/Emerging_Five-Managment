package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.AnsweredQuestionDto;
import com.emerging_five.managment.entity.AnsweredQuestion;

import java.util.ArrayList;
import java.util.List;

public final class    AnsweredQuestionMapper {

    private AnsweredQuestionMapper() {}

    public static AnsweredQuestionDto toDto(AnsweredQuestion entity) {
        if (entity == null) return null;
        AnsweredQuestionDto dto = new AnsweredQuestionDto();
        dto.setId(entity.getId());
        dto.setQuestionName(entity.getQuestionName());
        dto.setDescription(entity.getDescription());
        dto.setAnswers(entity.getAnswers());
        return dto;
    }

    public static AnsweredQuestion toEntity(AnsweredQuestionDto dto) {
        if (dto == null) return null;
        AnsweredQuestion entity = new AnsweredQuestion();
        entity.setId(dto.getId());
        entity.setQuestionName(dto.getQuestionName());
        entity.setDescription(dto.getDescription());
        entity.setAnswers(dto.getAnswers());
        // Back-reference to FilledForm will be set by FilledFormMapper
        return entity;
    }

    public static List<AnsweredQuestionDto> toDtoList(List<AnsweredQuestion> entities) {
        if (entities == null) return null;
        List<AnsweredQuestionDto> list = new ArrayList<>(entities.size());
        for (AnsweredQuestion a : entities) {
            list.add(toDto(a));
        }
        return list;
    }

    public static List<AnsweredQuestion> toEntityList(List<AnsweredQuestionDto> dtos) {
        if (dtos == null) return null;
        List<AnsweredQuestion> list = new ArrayList<>(dtos.size());
        for (AnsweredQuestionDto dto : dtos) {
            list.add(toEntity(dto));
        }
        return list;
    }
}
