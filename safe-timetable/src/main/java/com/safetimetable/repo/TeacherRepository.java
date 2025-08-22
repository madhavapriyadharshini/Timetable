package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.Teacher;
import java.util.*;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
