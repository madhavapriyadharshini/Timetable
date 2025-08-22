package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.*;
import java.util.*;

@Repository
public interface ClassTimetableRepository extends JpaRepository<ClassTimetable, Long> {
    boolean existsByGradeAndSectionAndDayOfWeekAndPeriod(Grade grade, Section section, DayOfWeekEnum dayOfWeek, int period);
    boolean existsByTeacherAndDayOfWeekAndPeriod(Teacher teacher, DayOfWeekEnum dayOfWeek, int period);
    List<ClassTimetable> findByTeacherTeacherId(Long teacherId);
}
