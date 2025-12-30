package com.emerging_five.managment.repository;

import com.emerging_five.managment.entity.FilledForm;

import com.emerging_five.managment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilledFormRepo extends JpaRepository<FilledForm,Integer> {
  List<FilledForm> findByUser(User user);
  List<FilledForm> findById(int id);


}
