package uk.gov.dwp.tests.utils;

import io.restassured.response.Response;

public final class JsonPathSupport {

    private JsonPathSupport() {
    }

    public static String firstNonBlankString(Response response, String... paths) {
        for (String path : paths) {
            try {
                String value = response.jsonPath().getString(path);
                if (value != null && !value.isBlank() && !"null".equalsIgnoreCase(value)) {
                    return value;
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }
}
