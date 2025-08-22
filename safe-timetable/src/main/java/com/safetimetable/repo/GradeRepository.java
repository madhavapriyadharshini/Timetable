package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.Grade;
import java.util.*;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
}
