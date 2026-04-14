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
import uk.gov.dwp.tests.utils.TestDataFactory;

import static org.assertj.core.api.Assertions.assertThat;

class AuthorizationTest extends BaseTest {

    private final CourseClient courseClient = new CourseClient();
    private final EnrollmentClient enrollmentClient = new EnrollmentClient();

    @Test
    @DisplayName("Student is not allowed to create a course")
    void studentShouldNotCreateCourse() {
        String studentToken = AuthSupport.studentToken();
        CreateCourseRequest request = TestDataFactory.newCourse(Config.instructorUsername());

        Response response = courseClient.createCourse(studentToken, request);

        assertThat(response.statusCode()).isIn(401, 403);
    }

    @Test
    @DisplayName("Unauthenticated user cannot enrol in a course")
    void unauthenticatedUserCannotEnrol() {
        EnrollmentActionRequest request = EnrollmentActionRequest.builder()
                .username(Config.studentUsername())
                .courseCode("UNKNOWN-CODE")
                .build();

        Response response = enrollmentClient.enrol("", request);

        assertThat(response.statusCode()).isIn(401, 403);
    }
}
