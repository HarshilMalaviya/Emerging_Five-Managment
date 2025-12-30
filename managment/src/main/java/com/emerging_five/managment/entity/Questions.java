package com.emerging_five.managment.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table
@Data
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;
    private String lable;
    private String questionName;
    private String description;
    @Enumerated(EnumType.STRING)
    private AnswerType answerType;
    private String validationType;

    @ElementCollection
    @CollectionTable(
            name = "question_answers",
            joinColumns = @JoinColumn(name = "question_id")
    )
    @Column(name = "answer")
    private List<String> answers;
    @Column(nullable = true)
    private Boolean required;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_id",nullable = false)
    @JsonIgnore
    private Form form;
}

