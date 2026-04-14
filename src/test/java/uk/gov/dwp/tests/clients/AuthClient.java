package uk.gov.dwp.tests.clients;

import io.restassured.response.Response;
import uk.gov.dwp.tests.models.LoginRequest;

import static io.restassured.RestAssured.given;

public class AuthClient {

    public Response loginStudent(String username, String password) {
        return given()
                .contentType("application/json")
                .body(LoginRequest.builder()
                        .username(username)
                        .password(password)
                        .build())
                .when()
                .post("/student/login");
    }

    public Response loginInstructor(String username, String password) {
        return given()
                .contentType("application/json")
                .body(LoginRequest.builder()
                        .username(username)
                        .password(password)
                        .build())
                .when()
                .post("/instructor/login");
    }
}
