package com.emerging_five.managment.repository;

import com.emerging_five.managment.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepo extends JpaRepository<Questions,Integer> {
    Questions findById (int id);
}
