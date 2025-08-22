package com.safetimetable.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "ss_t_section")
public class Section {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sectionId;

    @ManyToOne(optional = false)
    private Grade grade;

    @Column(nullable = false)
    private String name; // e.g., "A"

    public Section(){}
    public Section(Grade grade, String name){this.grade=grade; this.name=name;}

    public Long getSectionId(){return sectionId;}
    public Grade getGrade(){return grade;}
    public void setGrade(Grade g){this.grade=g;}
    public String getName(){return name;}
    public void setName(String n){this.name=n;}
}
