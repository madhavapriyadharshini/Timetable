package com.safetimetable.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.safetimetable.domain.*;
import com.safetimetable.dto.CreateOrUpdateTimetableRequest;
import com.safetimetable.error.ConflictException;
import com.safetimetable.repo.*;

@Service
public class TimetableService {
    private final SchoolRepository schoolRepo;
    private final GradeRepository gradeRepo;
    private final SectionRepository sectionRepo;
    private final SubjectRepository subjectRepo;
    private final TeacherRepository teacherRepo;
    private final ClassTimetableRepository timetableRepo;

    public TimetableService(SchoolRepository schoolRepo, GradeRepository gradeRepo, SectionRepository sectionRepo,
                            SubjectRepository subjectRepo, TeacherRepository teacherRepo, ClassTimetableRepository timetableRepo) {
        this.schoolRepo = schoolRepo;
        this.gradeRepo = gradeRepo;
        this.sectionRepo = sectionRepo;
        this.subjectRepo = subjectRepo;
        this.teacherRepo = teacherRepo;
        this.timetableRepo = timetableRepo;
    }

    private ClassTimetable fromRequest(CreateOrUpdateTimetableRequest req){
        School school = schoolRepo.findById(req.schoolId).orElseThrow(() -> new IllegalArgumentException("Invalid schoolId"));
        Grade grade = gradeRepo.findById(req.gradeId).orElseThrow(() -> new IllegalArgumentException("Invalid gradeId"));
        Section section = sectionRepo.findById(req.sectionId).orElseThrow(() -> new IllegalArgumentException("Invalid sectionId"));
        Subject subject = subjectRepo.findById(req.subjectId).orElseThrow(() -> new IllegalArgumentException("Invalid subjectId"));
        Teacher teacher = teacherRepo.findById(req.teacherId).orElseThrow(() -> new IllegalArgumentException("Invalid teacherId"));

        // sanity: ensure relationships align (grade belongs to school, etc.) - light checks
        if (!grade.getSchool().getSchoolId().equals(school.getSchoolId()))
            throw new IllegalArgumentException("grade does not belong to school");
        if (!section.getGrade().getGradeId().equals(grade.getGradeId()))
            throw new IllegalArgumentException("section does not belong to grade");
        if (!subject.getSchool().getSchoolId().equals(school.getSchoolId()))
            throw new IllegalArgumentException("subject does not belong to school");
        if (!teacher.getSchool().getSchoolId().equals(school.getSchoolId()))
            throw new IllegalArgumentException("teacher does not belong to school");

        return new ClassTimetable(school, grade, section, subject, teacher, req.dayOfWeek, req.period);
    }

    @Transactional
    public ClassTimetable create(CreateOrUpdateTimetableRequest req){
        validateSlot(req, null);
        ClassTimetable entity = fromRequest(req);
        return timetableRepo.save(entity);
    }

    @Transactional
    public ClassTimetable update(Long id, CreateOrUpdateTimetableRequest req){
        ClassTimetable existing = timetableRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Timetable not found"));
        validateSlot(req, id);
        ClassTimetable updated = fromRequest(req);
        existing.setSchool(updated.getSchool());
        existing.setGrade(updated.getGrade());
        existing.setSection(updated.getSection());
        existing.setSubject(updated.getSubject());
        existing.setTeacher(updated.getTeacher());
        existing.setDayOfWeek(updated.getDayOfWeek());
        existing.setPeriod(updated.getPeriod());
        return existing;
    }

    private void validateSlot(CreateOrUpdateTimetableRequest req, Long currentId){
        // Check 1: slot vacancy (grade+section+subject+day+period has no other teacher)
        boolean slotTaken = timetableRepo.existsByGradeAndSectionAndDayOfWeekAndPeriod(
            gradeRepo.findById(req.gradeId).orElseThrow(),
            sectionRepo.findById(req.sectionId).orElseThrow(),
            req.dayOfWeek, req.period
        );
        if (slotTaken) {
            // if updating the same record, allow; otherwise conflict
            if (currentId == null || !timetableRepo.findById(currentId).map(tt ->
                    tt.getGrade().getGradeId().equals(req.gradeId) &&
                    tt.getSection().getSectionId().equals(req.sectionId) &&
                    tt.getDayOfWeek() == req.dayOfWeek && tt.getPeriod()==req.period
                ).orElse(false)) {
                throw new ConflictException("Slot already filled for this class (grade+section) at given day+period");
            }
        }

        // Check 2: teacher not busy at same time
        boolean teacherBusy = timetableRepo.existsByTeacherAndDayOfWeekAndPeriod(
            teacherRepo.findById(req.teacherId).orElseThrow(),
            req.dayOfWeek, req.period
        );
        if (teacherBusy) {
            if (currentId == null || !timetableRepo.findById(currentId).map(tt ->
                    tt.getTeacher().getTeacherId().equals(req.teacherId) &&
                    tt.getDayOfWeek() == req.dayOfWeek && tt.getPeriod()==req.period
                ).orElse(false)) {
                throw new ConflictException("Teacher already assigned to another class at the same time");
            }
        }
    }
}
