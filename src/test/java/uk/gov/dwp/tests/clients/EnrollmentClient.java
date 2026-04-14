package uk.gov.dwp.tests.clients;

import io.restassured.response.Response;
import uk.gov.dwp.tests.models.EnrollmentActionRequest;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class EnrollmentClient {

    public Response enrol(String token, EnrollmentActionRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(request)
                .when()
                .post("/enrolments/enrol");
    }

    public Response drop(String token, EnrollmentActionRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(request)
                .when()
                .post("/enrolments/drop");
    }

    public Response history(String token, EnrollmentActionRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(Map.of("username", request.getUsername()))
                .when()
                .post("/enrolments/history");
    }

    public Response active(String token, EnrollmentActionRequest request) {
        return given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body(Map.of("username", request.getUsername()))
                .when()
                .post("/enrolments/active");
    }
}
