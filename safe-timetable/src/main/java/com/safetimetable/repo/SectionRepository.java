package com.safetimetable.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.safetimetable.domain.Section;
import java.util.*;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {
}
