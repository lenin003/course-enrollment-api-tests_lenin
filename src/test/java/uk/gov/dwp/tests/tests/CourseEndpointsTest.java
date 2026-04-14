package uk.gov.dwp.tests.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uk.gov.dwp.tests.clients.CourseClient;
import uk.gov.dwp.tests.config.BaseTest;
import uk.gov.dwp.tests.config.Config;
import uk.gov.dwp.tests.models.CreateCourseRequest;
import uk.gov.dwp.tests.utils.JsonPathSupport;
import uk.gov.dwp.tests.utils.TestDataFactory;

import static org.assertj.core.api.Assertions.assertThat;

class CourseEndpointsTest extends BaseTest {

    private final CourseClient courseClient = new CourseClient();

    @Test
    @DisplayName("Instructor can create a course")
    void shouldCreateCourseAsInstructor() {
        String instructorToken = AuthSupport.instructorToken();
        CreateCourseRequest request = TestDataFactory.newCourse(Config.instructorUsername());

        Response response = courseClient.createCourse(instructorToken, request);

        assertThat(response.statusCode()).isIn(200, 201);

        String createdCourseId = JsonPathSupport.firstNonBlankString(
                response,
                Config.get("course.id.json.path"),
                "id",
                "courseId",
                "data.id");
        if (createdCourseId == null || createdCourseId.isBlank()) {
            Response searchResponse = courseClient.searchByTitle(instructorToken, request.getTitle());
            searchResponse.then().statusCode(200);
            createdCourseId = JsonPathSupport.firstNonBlankString(
                    searchResponse,
                    "find { it.title == '" + request.getTitle() + "' }.id",
                    "find { it.title == '" + request.getTitle() + "' }._id",
                    "[0].id",
                    "[0]._id");
        }
        String createdTitle = JsonPathSupport.firstNonBlankString(
                response,
                "title",
                "data.title");
        if (createdTitle == null || createdTitle.isBlank()) {
            Response searchResponse = courseClient.searchByTitle(instructorToken, request.getTitle());
            searchResponse.then().statusCode(200);
            createdTitle = JsonPathSupport.firstNonBlankString(
                    searchResponse,
                    "find { it.title == '" + request.getTitle() + "' }.title",
                    "[0].title");
        }

        assertThat(createdCourseId).as("Created course id").isNotBlank();
        if (createdTitle != null) {
            assertThat(createdTitle).as("Created course title").isEqualTo(request.getTitle());
        }
    }

    @Test
    @DisplayName("Instructor can delete a course")
    void shouldDeleteCourseAsInstructor() {
        String instructorToken = AuthSupport.instructorToken();
        CreateCourseRequest request = TestDataFactory.newCourse(Config.instructorUsername());

        Response createResponse = courseClient.createCourse(instructorToken, request);
        assertThat(createResponse.statusCode()).isIn(200, 201);

        String courseId = JsonPathSupport.firstNonBlankString(
                createResponse,
                Config.get("course.id.json.path"),
                "id",
                "courseId",
                "data.id");
        if (courseId == null || courseId.isBlank()) {
            Response searchResponse = courseClient.searchByTitle(instructorToken, request.getTitle());
            searchResponse.then().statusCode(200);
            courseId = JsonPathSupport.firstNonBlankString(
                    searchResponse,
                    "find { it.title == '" + request.getTitle() + "' }.id",
                    "find { it.title == '" + request.getTitle() + "' }._id",
                    "[0].id",
                    "[0]._id");
        }

        assertThat(courseId).as("Course id for delete").isNotBlank();

        Response deleteResponse = courseClient.deleteCourse(instructorToken, courseId);
        assertThat(deleteResponse.statusCode()).isIn(200, 204);
    }

    @Test
    @DisplayName("Search all courses returns a response body")
    void shouldReturnAllCourses() {
        Response response = courseClient.getAllCourses();

        response.then().statusCode(200);
        assertThat(response.asString()).isNotBlank();
    }

    @Test
    @DisplayName("Search by title returns the created course")
    void shouldSearchCourseByTitle() {
        String instructorToken = AuthSupport.instructorToken();
        CreateCourseRequest request = TestDataFactory.newCourse(Config.instructorUsername());

        Response createResponse = courseClient.createCourse(instructorToken, request);
        assertThat(createResponse.statusCode()).isIn(200, 201);

        Response searchResponse = courseClient.searchByTitle(instructorToken, request.getTitle());

        searchResponse.then().statusCode(200);
        assertThat(searchResponse.asString()).contains(request.getTitle());
    }

    @Test
    @DisplayName("Check availability returns information for the created course code")
    void shouldReturnCourseAvailability() {
        String instructorToken = AuthSupport.instructorToken();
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

        Response availabilityResponse = courseClient.checkAvailability(courseCode);

        availabilityResponse.then().statusCode(200);
        assertThat(availabilityResponse.asString()).isNotBlank();
    }
}
