# Safe Timetable (Java 17, Spring Boot 3.1.6)

Implements **Teacher Timetable Management – Add/Edit API with Validations** from your spec:

- No duplicate teacher for (grade+section+subject+day+period)
- Teacher cannot be double-booked (same day+period)
- Day limited to Monday–Saturday (enum enforced)
- Period 1–8 (validation)
- Edit reassigns cleanly
- Endpoints for CRUD, view teacher timetable, and free slots
- H2 in-memory database with seed data
- Simple static frontend at `/`

## Run

```bash
# in project root
./mvnw spring-boot:run   # if wrapper added later
# or with Maven installed
mvn clean spring-boot:run
```

Open: `http://localhost:8080/`

## API Quick Ref

- `POST /api/timetables` — create
- `PUT /api/timetables/{id}` — update
- `GET /api/timetables` — list
- `GET /api/timetables/teacher/{teacherId}` — teacher view
- `GET /api/timetables/free-slots?gradeId=&sectionId=&day=` — free periods

## Notes

- DB level uniqueness: `(grade_id, section_id, dayOfWeek, period)`
- Service-level checks prevent teacher conflicts
- Seed users/subjects/grades included in `data.sql`
