package uk.gov.dwp.tests.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uk.gov.dwp.tests.config.BaseTest;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

class StatusTest extends BaseTest {

    @Test
    @DisplayName("Status endpoint confirms the server is running")
    void shouldReturnHealthyStatus() {
        String status = given()
                .when()
                .get("/status")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getString("status");

        assertThat(status).isEqualTo("Server is running");
    }
}
