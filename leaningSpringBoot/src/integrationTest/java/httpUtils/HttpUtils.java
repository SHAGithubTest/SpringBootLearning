package httpUtils;

import utilities.IntegrationTestProperties;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public final class HttpUtils {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    private HttpUtils() {
    }

    public static ApiResponse get(String path) throws IOException, InterruptedException {
        return send(HttpRequest.newBuilder(uri(path)).GET().build());
    }

    public static ApiResponse post(String path, String body) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(uri(path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return send(request);
    }

    public static ApiResponse delete(String path) throws IOException, InterruptedException {
        return send(HttpRequest.newBuilder(uri(path)).DELETE().build());
    }

    private static ApiResponse send(HttpRequest request) throws IOException, InterruptedException {
        HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.printf(
                "%s %s -> %d%n%s%n",
                request.method(),
                request.uri(),
                response.statusCode(),
                response.body()
        );
        return new ApiResponse(response.statusCode(), response.body());
    }

    private static URI uri(String path) {
        return URI.create(IntegrationTestProperties.baseUrl() + path);
    }
}
