package uk.gov.dwp.tests.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCourseRequest {
    private String title;
    private String instructor;
    private String courseCode;
    private String category;
    private Integer totalCapacity;
    private String startDate;
    private String endDate;
}
