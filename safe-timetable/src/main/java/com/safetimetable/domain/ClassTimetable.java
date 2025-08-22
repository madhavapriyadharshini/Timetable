package com.safetimetable.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "ss_t_class_timetable",
       uniqueConstraints = {
           @UniqueConstraint(name="uk_class_slot", columnNames = {"grade_id","section_id","dayOfWeek","period"})
       })
public class ClassTimetable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long timetableId;

    @ManyToOne(optional = false)
    private School school;

    @ManyToOne(optional = false)
    @JoinColumn(name="grade_id")
    private Grade grade;

    @ManyToOne(optional = false)
    @JoinColumn(name="section_id")
    private Section section;

    @ManyToOne(optional = false)
    private Subject subject;

    @ManyToOne(optional = false)
    private Teacher teacher;

    @Enumerated(EnumType.STRING)
    @NotNull
    private DayOfWeekEnum dayOfWeek;

    @Min(1) @Max(8)
    private int period;

    public ClassTimetable(){}

    public ClassTimetable(School school, Grade grade, Section section, Subject subject, Teacher teacher, DayOfWeekEnum dayOfWeek, int period){
        this.school=school; this.grade=grade; this.section=section; this.subject=subject; this.teacher=teacher; this.dayOfWeek=dayOfWeek; this.period=period;
    }

    public Long getTimetableId(){return timetableId;}
    public School getSchool(){return school;}
    public void setSchool(School s){this.school=s;}
    public Grade getGrade(){return grade;}
    public void setGrade(Grade g){this.grade=g;}
    public Section getSection(){return section;}
    public void setSection(Section s){this.section=s;}
    public Subject getSubject(){return subject;}
    public void setSubject(Subject s){this.subject=s;}
    public Teacher getTeacher(){return teacher;}
    public void setTeacher(Teacher t){this.teacher=t;}
    public DayOfWeekEnum getDayOfWeek(){return dayOfWeek;}
    public void setDayOfWeek(DayOfWeekEnum d){this.dayOfWeek=d;}
    public int getPeriod(){return period;}
    public void setPeriod(int p){this.period=p;}
}
