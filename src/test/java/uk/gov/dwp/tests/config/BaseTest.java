package uk.gov.dwp.tests.config;

import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {

    @BeforeAll
    static void setUpBaseConfiguration() {
        RestAssured.baseURI = Config.get("base.uri");
        RestAssured.defaultParser = Parser.JSON;
    }
}
