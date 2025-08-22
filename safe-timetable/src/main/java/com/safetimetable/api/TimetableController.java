package com.safetimetable.api;

import com.safetimetable.domain.*;
import com.safetimetable.dto.CreateOrUpdateTimetableRequest;
import com.safetimetable.repo.*;
import com.safetimetable.service.TimetableService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class TimetableController {
    private final TimetableService service;
    private final ClassTimetableRepository timetableRepo;
    private final TeacherRepository teacherRepo;
    private final GradeRepository gradeRepo;
    private final SectionRepository sectionRepo;

    public TimetableController(TimetableService service, ClassTimetableRepository timetableRepo,
                               TeacherRepository teacherRepo, GradeRepository gradeRepo, SectionRepository sectionRepo) {
        this.service = service;
        this.timetableRepo = timetableRepo;
        this.teacherRepo = teacherRepo;
        this.gradeRepo = gradeRepo;
        this.sectionRepo = sectionRepo;
    }

    @PostMapping("/timetables")
    public ResponseEntity<ClassTimetable> create(@Valid @RequestBody CreateOrUpdateTimetableRequest req){
        return ResponseEntity.ok(service.create(req));
    }

    @PutMapping("/timetables/{id}")
    public ResponseEntity<ClassTimetable> update(@PathVariable Long id, @Valid @RequestBody CreateOrUpdateTimetableRequest req){
        return ResponseEntity.ok(service.update(id, req));
    }

    @GetMapping("/timetables")
    public List<ClassTimetable> list(){
        return timetableRepo.findAll();
    }

    @GetMapping("/timetables/teacher/{teacherId}")
    public List<ClassTimetable> byTeacher(@PathVariable Long teacherId){
        return timetableRepo.findByTeacherTeacherId(teacherId);
    }

    @GetMapping("/timetables/free-slots")
    public Map<String, Object> freeSlots(@RequestParam Long gradeId, @RequestParam Long sectionId, @RequestParam DayOfWeekEnum day){
        // periods 1..8 that are empty for the specific class
        List<Integer> all = new ArrayList<>();
        for (int i=1;i<=8;i++) all.add(i);
        List<ClassTimetable> entries = timetableRepo.findAll();
        Set<Integer> taken = new HashSet<>();
        for (ClassTimetable tt : entries){
            if (tt.getGrade().getGradeId().equals(gradeId) && tt.getSection().getSectionId().equals(sectionId) && tt.getDayOfWeek()==day){
                taken.add(tt.getPeriod());
            }
        }
        all.removeAll(taken);
        Map<String,Object> resp = new HashMap<>();
        resp.put("gradeId", gradeId);
        resp.put("sectionId", sectionId);
        resp.put("day", day);
        resp.put("freePeriods", all);
        return resp;
    }
}
