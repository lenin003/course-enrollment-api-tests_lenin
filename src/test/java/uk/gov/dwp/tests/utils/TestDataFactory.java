package uk.gov.dwp.tests.utils;

import uk.gov.dwp.tests.models.CreateCourseRequest;

import java.time.Instant;
import java.time.LocalDate;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static CreateCourseRequest newCourse(String instructorUsername) {
        String unique = String.valueOf(Instant.now().toEpochMilli());
        LocalDate startDate = LocalDate.now().plusDays(7);
        LocalDate endDate = startDate.plusDays(60);
        return CreateCourseRequest.builder()
                .title("API Automation Course " + unique)
                .instructor(instructorUsername)
                .courseCode("AUTO-" + unique)
                .category("Testing")
                .totalCapacity(10)
                .startDate(startDate.toString())
                .endDate(endDate.toString())
                .build();
    }
}
