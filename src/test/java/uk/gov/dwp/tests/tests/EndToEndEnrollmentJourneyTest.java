package uk.gov.dwp.tests.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uk.gov.dwp.tests.clients.CourseClient;
import uk.gov.dwp.tests.clients.EnrollmentClient;
import uk.gov.dwp.tests.config.BaseTest;
import uk.gov.dwp.tests.config.Config;
import uk.gov.dwp.tests.models.CreateCourseRequest;
import uk.gov.dwp.tests.models.EnrollmentActionRequest;
import uk.gov.dwp.tests.utils.JsonPathSupport;
import uk.gov.dwp.tests.utils.TestDataFactory;

import static org.assertj.core.api.Assertions.assertThat;

class EndToEndEnrollmentJourneyTest extends BaseTest {

    private final CourseClient courseClient = new CourseClient();
    private final EnrollmentClient enrollmentClient = new EnrollmentClient();

    @Test
    @DisplayName("Student can login, search course, check availability, enrol and drop successfully")
    void shouldCompleteStudentEndToEndJourney() {
        String instructorToken = AuthSupport.instructorToken();
        String studentToken = AuthSupport.studentToken();

        CreateCourseRequest request = TestDataFactory.newCourse(Config.instructorUsername());
        Response createResponse = courseClient.createCourse(instructorToken, request);
        assertThat(createResponse.statusCode()).isIn(200, 201);

        String courseCode = JsonPathSupport.firstNonBlankString(
                createResponse,
                Config.get("course.code.json.path"),
                "courseCode",
                "code",
                "data.courseCode");
        if (courseCode == null || courseCode.isBlank()) {
            courseCode = request.getCourseCode();
        }

        Response searchResponse = courseClient.searchByTitle(studentToken, request.getTitle());
        searchResponse.then().statusCode(200);
        assertThat(searchResponse.asString()).contains(request.getTitle());

        Response availabilityResponse = courseClient.checkAvailability(courseCode);
        availabilityResponse.then().statusCode(200);

        EnrollmentActionRequest enrollmentRequest = EnrollmentActionRequest.builder()
                .username(Config.studentUsername())
                .courseCode(courseCode)
                .build();

        Response enrolResponse = enrollmentClient.enrol(studentToken, enrollmentRequest);
        assertThat(enrolResponse.statusCode()).isIn(200, 201);

        Response activeResponse = enrollmentClient.active(studentToken, enrollmentRequest);
        activeResponse.then().statusCode(200);
        assertThat(activeResponse.asString()).contains(courseCode);

        Response historyResponse = enrollmentClient.history(studentToken, enrollmentRequest);
        historyResponse.then().statusCode(200);
        assertThat(historyResponse.asString()).contains(courseCode);

        Response dropResponse = enrollmentClient.drop(studentToken, enrollmentRequest);
        assertThat(dropResponse.statusCode()).isIn(200, 201);

        Response activeAfterDropResponse = enrollmentClient.active(studentToken, enrollmentRequest);
        activeAfterDropResponse.then().statusCode(200);
    }
}
