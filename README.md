# Course Enrollment API Tests

Author: Lenin Akurati

This project contains Java API automation tests for the Course Enrollment API exercise.

## Tech Stack
- Java 21
- Maven
- REST Assured
- JUnit 5
- AssertJ
- Jackson
- Lombok

## Test Coverage
- Status/health check
- End-to-end student enrolment journey
- Course endpoint coverage for:
  - create
  - delete
  - search all
  - search by title
  - check availability
- Basic authorization checks

## Configuration
Update [`src/test/resources/test-config.properties`](/Users/leninakurati/Downloads/course-enrollment-api-tests_Lenin_DWP/src/test/resources/test-config.properties) before execution.

Example:

```properties
base.uri=https://courseenrollmentapimanagementsystem.onrender.com
candidate.id=17046079
student.password=secPass341
instructor.password=secPass341
auth.token.json.path=token
course.id.json.path=id
course.code.json.path=courseCode
```

Usernames are generated from `candidate.id` in this format:
- `student_<candidateId><candidateId>`
- `instructor_<candidateId><candidateId>`

## Run Tests
```bash
mvn test
```
