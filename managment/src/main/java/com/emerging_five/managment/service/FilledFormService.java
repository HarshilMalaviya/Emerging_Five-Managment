package com.emerging_five.managment.service;


import com.emerging_five.managment.entity.FilledForm;
import com.emerging_five.managment.entity.Form;
import com.emerging_five.managment.entity.User;

import com.emerging_five.managment.repository.FilledFormRepo;
import com.emerging_five.managment.repository.FormRepo;
import com.emerging_five.managment.repository.UserRepo;
import com.emerging_five.managment.utility.Formtitle;
import com.emerging_five.managment.utility.GetAuthenticateUser;
import com.emerging_five.managment.dto.FilledFormDto;
import com.emerging_five.managment.mapper.FilledFormMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FilledFormService {
    private final FilledFormRepo filledFormRepo;
    private final FormRepo formRepo;
    private final GetAuthenticateUser getAuthenticateUser;

    public FilledForm saveFilledForm(FilledForm filledForm) {


        Form form = formRepo.findById(filledForm.getFormId()).get();
        filledForm.setFormTitle(form.getTitle());
        filledForm.setDescription(form.getText());
        filledForm.setCompletedDate(LocalDate.now());
        filledForm.setCreatedBy(form.getUser().getDbUsername());
        if (filledForm.getAnsweredQuestions() == null) {
            filledForm.setAnsweredQuestions(new ArrayList<>());
        }
        filledForm.setUser(getAuthenticateUser.getAuthenticatedUser());

        return filledFormRepo.save(filledForm);
    }
    public List<FilledForm> completeForm(){

        return filledFormRepo.findByUser(getAuthenticateUser.getAuthenticatedUser());
    }
    public List<Formtitle> getAllFormForSearch() {

        User user = getAuthenticateUser.getAuthenticatedUser();

            List<String> filledFormIds =
                    filledFormRepo.findByUser(user)
                            .stream()
                            .map(FilledForm::getFormId)
                            .toList();

            return formRepo.findAll()
                    .stream()
                    .filter(form -> !filledFormIds.contains(form.getId()))
                    .map(form -> new Formtitle(form.getTitle(), form.getId()))
                    .collect(Collectors.toList());

    }

}
