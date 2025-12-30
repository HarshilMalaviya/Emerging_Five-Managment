package com.emerging_five.managment.repository;

import com.emerging_five.managment.entity.Form;
import com.emerging_five.managment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface FormRepo extends JpaRepository<Form,String> {
    List<Form> findAllByUser(User user);
    Optional<Form> findById (String id);

}
