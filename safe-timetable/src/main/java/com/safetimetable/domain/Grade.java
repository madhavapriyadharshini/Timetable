package com.safetimetable.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ss_t_grade")
public class Grade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long gradeId;

    @ManyToOne(optional = false)
    private School school;

    @Column(nullable = false)
    private String name; // e.g., "Grade 6"

    public Grade(){}
    public Grade(School school, String name){this.school=school; this.name=name;}

    public Long getGradeId(){return gradeId;}
    public School getSchool(){return school;}
    public void setSchool(School s){this.school=s;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
}
