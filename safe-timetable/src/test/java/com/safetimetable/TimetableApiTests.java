package com.safetimetable;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetimetable.domain.DayOfWeekEnum;
import com.safetimetable.dto.CreateOrUpdateTimetableRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TimetableApiTests {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;

    @Test
    void createAndConflictChecks() throws Exception {
        CreateOrUpdateTimetableRequest req = new CreateOrUpdateTimetableRequest();
        req.schoolId=1L; req.gradeId=1L; req.sectionId=1L; req.subjectId=1L; req.teacherId=1L; req.dayOfWeek= DayOfWeekEnum.Monday; req.period=1;
        mvc.perform(post("/api/timetables").contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(req)))
            .andExpect(status().isOk());

        // Same class slot should conflict
        CreateOrUpdateTimetableRequest otherTeacher = new CreateOrUpdateTimetableRequest();
        otherTeacher.schoolId=1L; otherTeacher.gradeId=1L; otherTeacher.sectionId=1L; otherTeacher.subjectId=2L; otherTeacher.teacherId=2L; otherTeacher.dayOfWeek= DayOfWeekEnum.Monday; otherTeacher.period=1;
        mvc.perform(post("/api/timetables").contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(otherTeacher)))
            .andExpect(status().isConflict());

        // Same teacher same time different grade must conflict
        CreateOrUpdateTimetableRequest teacherBusy = new CreateOrUpdateTimetableRequest();
        teacherBusy.schoolId=1L; teacherBusy.gradeId=2L; teacherBusy.sectionId=1L; teacherBusy.subjectId=1L; teacherBusy.teacherId=1L; teacherBusy.dayOfWeek= DayOfWeekEnum.Monday; teacherBusy.period=1;
        mvc.perform(post("/api/timetables").contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsString(teacherBusy)))
            .andExpect(status().isConflict());
    }
}
