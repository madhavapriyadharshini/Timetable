INSERT INTO ss_t_schools (school_id, name) VALUES (1, 'Springfield High');

-- Grades
INSERT INTO ss_t_grade (grade_id, school_school_id, name) VALUES (1, 1, 'Grade 6');
INSERT INTO ss_t_grade (grade_id, school_school_id, name) VALUES (2, 1, 'Grade 7');

-- Sections
INSERT INTO ss_t_section (section_id, grade_grade_id, name) VALUES (1, 1, 'A');
INSERT INTO ss_t_section (section_id, grade_grade_id, name) VALUES (2, 1, 'B');

-- Subjects
INSERT INTO ss_t_subject (subject_id, school_school_id, name) VALUES (1, 1, 'Maths');
INSERT INTO ss_t_subject (subject_id, school_school_id, name) VALUES (2, 1, 'Science');

-- Teachers
INSERT INTO ss_t_teacher (teacher_id, school_school_id, name, email) VALUES (1, 1, 'Alice', 'alice@example.com');
INSERT INTO ss_t_teacher (teacher_id, school_school_id, name, email) VALUES (2, 1, 'Bob', 'bob@example.com');
