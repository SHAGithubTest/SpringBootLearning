package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class IntegrationTestProperties {
    private static final String PROPERTIES_PATH = "properties/integration-test.properties";
    private static final String BASE_URL_PROPERTY = "api.baseUrl";

    private IntegrationTestProperties() {
    }

    public static String baseUrl() {
        Properties properties = new Properties();
        try (InputStream input = IntegrationTestProperties.class.getClassLoader()
                .getResourceAsStream(PROPERTIES_PATH)) {
            if (input == null) {
                throw new IllegalStateException("Integration test properties not found: " + PROPERTIES_PATH);
            }
            properties.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load integration test properties", exception);
        }

        String baseUrl = System.getProperty(BASE_URL_PROPERTY, properties.getProperty(BASE_URL_PROPERTY));
        if (baseUrl == null || baseUrl.isBlank()) {
            throw new IllegalStateException("Missing required property: " + BASE_URL_PROPERTY);
        }
        return baseUrl.replaceAll("/+$", "");
    }
}
