package uk.gov.dwp.tests.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = Config.class.getClassLoader().getResourceAsStream("test-config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("test-config.properties file was not found on the classpath.");
            }
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load test-config.properties.", e);
        }
    }

    private Config() {
    }

    public static String get(String key) {
        return System.getProperty(key, PROPERTIES.getProperty(key));
    }

    public static String studentUsername() {
        return generatedUsername("student");
    }

    public static String instructorUsername() {
        return generatedUsername("instructor");
    }

    private static String generatedUsername(String role) {
        String explicitUsername = get(role + ".username");
        if (explicitUsername != null && !explicitUsername.isBlank()) {
            return explicitUsername;
        }

        String candidateId = get("candidate.id");
        if (candidateId == null || candidateId.isBlank()) {
            throw new IllegalStateException(
                    "Set candidate.id or " + role + ".username in test-config.properties or via -D system properties.");
        }

        return role + "_" + candidateId + candidateId;
    }
}
