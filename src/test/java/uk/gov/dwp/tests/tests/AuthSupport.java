package uk.gov.dwp.tests.tests;

import io.restassured.response.Response;
import uk.gov.dwp.tests.clients.AuthClient;
import uk.gov.dwp.tests.config.Config;
import uk.gov.dwp.tests.utils.JsonPathSupport;

public final class AuthSupport {

    private static final AuthClient AUTH_CLIENT = new AuthClient();

    private AuthSupport() {
    }

    public static String studentToken() {
        Response response = AUTH_CLIENT.loginStudent(
                Config.studentUsername(),
                Config.get("student.password"));
        return extractToken(response);
    }

    public static String instructorToken() {
        Response response = AUTH_CLIENT.loginInstructor(
                Config.instructorUsername(),
                Config.get("instructor.password"));
        return extractToken(response);
    }

    private static String extractToken(Response response) {
        response.then().statusCode(200);

        String configuredPath = Config.get("auth.token.json.path");
        String token = JsonPathSupport.firstNonBlankString(
                response,
                configuredPath,
                "token",
                "accessToken",
                "jwt",
                "data.token");

        if (token == null || token.isBlank()) {
            throw new IllegalStateException(
                    "Login succeeded but no token was found. Update auth.token.json.path in test-config.properties.");
        }
        return token;
    }
}
