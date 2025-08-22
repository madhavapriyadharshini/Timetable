package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.School;
import java.util.*;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
}
