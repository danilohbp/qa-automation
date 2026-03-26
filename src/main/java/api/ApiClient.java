package api;

import core.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {

    private ApiClient() {
    }

    public static RequestSpecification request() {
        String apiHost = ConfigReader.get("apiHost");
        String apiBasePath = ConfigReader.get("apiBasePath");
        String systemApiKey = System.getProperty("apiKey");
        String configApiKey = ConfigReader.get("apiKey");

        String apiKey = systemApiKey != null && !systemApiKey.trim().isEmpty()
                ? systemApiKey
                : configApiKey;

        if (apiHost == null || apiHost.trim().isEmpty()) {
            throw new IllegalStateException("apiHost não configurado.");
        }

        if (apiBasePath == null || apiBasePath.trim().isEmpty()) {
            throw new IllegalStateException("apiBasePath não configurado.");
        }

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalStateException("apiKey não configurado.");
        }

        return new RequestSpecBuilder()
                .setBaseUri(apiHost.trim())
                .setBasePath(apiBasePath.trim())
                .setContentType(ContentType.JSON)
                .addHeader("x-api-key", apiKey.trim())
                .addHeader("User-Agent", "qa-automation-tests/1.0")
                .build();
    }
}
