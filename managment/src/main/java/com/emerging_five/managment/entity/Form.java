package com.emerging_five.managment.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
public class Form {
    @Id
    private String id;
    private String title;
    private String aliasName;
    private String module;
    private String characteristics;
    private String subCharacteristics;
    private String reccurence;
    private String startMonth;
    private String compliancePeriod;
    private Date effectiveDate;
    private String text;
    @OneToMany(
            mappedBy = "form",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<Questions> questions;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;
    private boolean isActive;

}
