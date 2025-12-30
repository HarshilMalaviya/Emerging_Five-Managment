package com.emerging_five.managment.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@Entity
@Table
public class FilledForm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String formId;
    private String formTitle;
    private String description;


    private String createdBy;

    private LocalDate completedDate;

    @OneToMany(
            mappedBy = "filledForm",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<AnsweredQuestion> answeredQuestions;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
}
