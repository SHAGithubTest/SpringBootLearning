package httpUtils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utilities.IntegrationTestProperties;

public final class RestAssuredUtils {
    private RestAssuredUtils() {
    }

    public static Response get(String path) {
        Response response = RestAssured.given()
                .baseUri(IntegrationTestProperties.baseUrl())
                .accept(ContentType.JSON)
                .get(path);
        logResponse("GET", path, response);
        return response;
    }

    public static Response post(String path, String body) {
        Response response = RestAssured.given()
                .baseUri(IntegrationTestProperties.baseUrl())
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(body)
                .post(path);
        logResponse("POST", path, response);
        return response;
    }

    public static Response delete(String path) {
        Response response = RestAssured.given()
                .baseUri(IntegrationTestProperties.baseUrl())
                .delete(path);
        logResponse("DELETE", path, response);
        return response;
    }

    private static void logResponse(String method, String path, Response response) {
        System.out.printf(
                "%s %s%s -> %d%n%s%n",
                method,
                IntegrationTestProperties.baseUrl(),
                path,
                response.statusCode(),
                response.getBody().asString()
        );
    }
}
