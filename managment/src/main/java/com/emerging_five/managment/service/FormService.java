package com.emerging_five.managment.service;

import com.emerging_five.managment.entity.Form;
import com.emerging_five.managment.entity.Questions;
import com.emerging_five.managment.repository.FormRepo;
import com.emerging_five.managment.repository.QuestionRepo;
import com.emerging_five.managment.utility.FormIdGenerator;
import com.emerging_five.managment.utility.GetAuthenticateUser;
import com.emerging_five.managment.dto.FormDto;
import com.emerging_five.managment.dto.QuestionsDto;
import com.emerging_five.managment.mapper.FormMapper;
import com.emerging_five.managment.mapper.QuestionsMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class FormService {
    private final FormRepo formRepo;
    private final QuestionRepo questionRepo;
    private final FormIdGenerator formIdGenerator;
    private final GetAuthenticateUser getAuthenticateUser;

    public Form saveForm(Form form){
        List<String> existingId = formRepo.findAll().stream().map(Form::getId).toList();
        String formId=formIdGenerator.generateFormId(existingId);
        form.setId(formId);
        form.setUser(getAuthenticateUser.getAuthenticatedUser());
        if (form.getQuestions() != null) {
            for (Questions question : form.getQuestions()) {
                question.setForm(form);
            }
        }
        return formRepo.save(form);
    }
    public List<Form> getAllFormByUser(){
        return formRepo.findAllByUser(getAuthenticateUser.getAuthenticatedUser());
    }
    public void deleteForm (String id){
        Form form = formRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No form exist"));

        List<Integer> questionIds = form.getQuestions().stream().map(Questions::getId).toList();
        questionRepo.deleteAllById(questionIds);

        formRepo.delete(form);
    }


    public Form editeForm(String id,Form form){
        Form form1=formRepo.findById(id).orElseThrow(()-> new RuntimeException("No form exist"));
        form1.setActive(form.isActive());
        form1.setAliasName(form.getAliasName());
        form1.setCharacteristics(form.getCharacteristics());
        form1.setCompliancePeriod(form.getCompliancePeriod());
        form1.setEffectiveDate(form.getEffectiveDate());
        form1.setModule(form.getModule());
        form1.setReccurence(form.getReccurence());
        form1.setStartMonth(form.getStartMonth());
        form1.setSubCharacteristics(form.getSubCharacteristics());
        form1.setText(form.getText());
        form1.setTitle(form.getTitle());
        if (form.getQuestions() != null) {

            form1.getQuestions().clear();

            for (Questions q : form.getQuestions()) {
                q.setForm(form1);
                form1.getQuestions().add(q);
            }
        }
        return formRepo.save(form1);
    }

    public Form getFormById(String id) {
        return formRepo.findById(id).get();
    }


    public FormDto getFormByIdDto(String id) {
        return FormMapper.toDto(getFormById(id));
    }
}
