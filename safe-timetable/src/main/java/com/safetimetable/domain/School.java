package com.safetimetable.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ss_t_schools")
public class School {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long schoolId;

    @Column(nullable = false, unique = true)
    private String name;

    public School() {}
    public School(String name){this.name=name;}

    public Long getSchoolId(){return schoolId;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
}
