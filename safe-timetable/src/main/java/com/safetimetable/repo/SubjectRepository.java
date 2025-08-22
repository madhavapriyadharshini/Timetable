package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.Subject;
import java.util.*;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
