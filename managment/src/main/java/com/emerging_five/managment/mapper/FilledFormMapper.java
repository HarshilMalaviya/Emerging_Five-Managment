package com.emerging_five.managment.mapper;

import com.emerging_five.managment.dto.AnsweredQuestionDto;
import com.emerging_five.managment.dto.FilledFormDto;
import com.emerging_five.managment.entity.AnsweredQuestion;
import com.emerging_five.managment.entity.FilledForm;

import java.util.ArrayList;
import java.util.List;

public final class FilledFormMapper {

    private FilledFormMapper() {}

    public static FilledFormDto toDto(FilledForm entity) {
        if (entity == null) return null;
        FilledFormDto dto = new FilledFormDto();
        dto.setId(entity.getId());
        dto.setFormId(entity.getFormId());
        dto.setFormTitle(entity.getFormTitle());
        dto.setDescription(entity.getDescription());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setCompletedDate(entity.getCompletedDate());
        dto.setAnsweredQuestions(AnsweredQuestionMapper.toDtoList(entity.getAnsweredQuestions()));
        return dto;
    }

    public static FilledForm toEntity(FilledFormDto dto) {
        if (dto == null) return null;
        FilledForm entity = new FilledForm();
        entity.setId(dto.getId());
        entity.setFormId(dto.getFormId());
        entity.setFormTitle(dto.getFormTitle());
        entity.setDescription(dto.getDescription());
        entity.setCreatedBy(dto.getCreatedBy());
        entity.setCompletedDate(dto.getCompletedDate());
        // Map answered questions with back-reference
        List<AnsweredQuestionDto> qDtos = dto.getAnsweredQuestions();
        if (qDtos != null) {
            List<AnsweredQuestion> qEntities = AnsweredQuestionMapper.toEntityList(qDtos);
            if (qEntities != null) {
                for (AnsweredQuestion q : qEntities) {
                    if (q != null) q.setFilledForm(entity);
                }
            }
            entity.setAnsweredQuestions(qEntities);
        }
        return entity;
    }

    public static List<FilledFormDto> toDtoList(List<FilledForm> entities) {
        if (entities == null) return null;
        List<FilledFormDto> list = new ArrayList<>(entities.size());
        for (FilledForm f : entities) {
            list.add(toDto(f));
        }
        return list;
    }

    public static List<FilledForm> toEntityList(List<FilledFormDto> dtos) {
        if (dtos == null) return null;
        List<FilledForm> list = new ArrayList<>(dtos.size());
        for (FilledFormDto dto : dtos) {
            list.add(toEntity(dto));
        }
        return list;
    }
}
