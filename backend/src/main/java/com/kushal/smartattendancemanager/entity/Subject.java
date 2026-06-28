package com.kushal.smartattendancemanager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "subjects")
@Data
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;

    private String subjectName;

    private String professorName;

    private Integer semester;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
