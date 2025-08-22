package com.safetimetable.dto;

import com.safetimetable.domain.DayOfWeekEnum;
import jakarta.validation.constraints.*;
public class CreateOrUpdateTimetableRequest {
    @NotNull public Long schoolId;
    @NotNull public Long gradeId;
    @NotNull public Long sectionId;
    @NotNull public Long subjectId;
    @NotNull public Long teacherId;
    @NotNull public DayOfWeekEnum dayOfWeek;
    @Min(1) @Max(8) public int period;
}
