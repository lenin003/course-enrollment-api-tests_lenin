package uk.gov.dwp.tests.clients;

import io.restassured.response.Response;
import uk.gov.dwp.tests.models.CreateCourseRequest;

import static io.restassured.RestAssured.given;

public class CourseClient {

    public Response createCourse(String token, CreateCourseRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(request)
                .when()
                .post("/courses");
    }

    public Response deleteCourse(String token, String courseId) {
        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/courses/{id}", courseId);
    }

    public Response updateCourse(String token, String courseId, CreateCourseRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(request)
                .when()
                .put("/courses/{id}", courseId);
    }

    public Response getAllCourses() {
        return given()
                .when()
                .get("/courses/all");
    }

    public Response searchByTitle(String title) {
        return given()
                .when()
                .get("/courses/title/{title}", title);
    }

    public Response searchByTitle(String token, String title) {
        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/courses/title/{title}", title);
    }

    public Response searchByInstructor(String instructor) {
        return given()
                .when()
                .get("/courses/instructor/{instructor}", instructor);
    }

    public Response checkAvailability(String courseCode) {
        return given()
                .when()
                .get("/courses/availability/{courseCode}", courseCode);
    }
}
