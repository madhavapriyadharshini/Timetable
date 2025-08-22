package com.safetimetable.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ss_t_teacher")
public class Teacher {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teacherId;

    @ManyToOne(optional = false)
    private School school;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    public Teacher(){}
    public Teacher(School school, String name, String email){this.school=school; this.name=name; this.email=email;}

    public Long getTeacherId(){return teacherId;}
    public School getSchool(){return school;}
    public void setSchool(School s){this.school=s;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
}
