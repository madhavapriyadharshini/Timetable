package com.safetimetable.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ss_t_subject")
public class Subject {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;

    @ManyToOne(optional = false)
    private School school;

    @Column(nullable = false)
    private String name;

    public Subject(){}
    public Subject(School school, String name){this.school=school; this.name=name;}

    public Long getSubjectId(){return subjectId;}
    public School getSchool(){return school;}
    public void setSchool(School s){this.school=s;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
}
