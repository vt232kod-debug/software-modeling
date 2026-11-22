package ua.ztu.mapz.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HealthServerTest {

    private HttpResponse<String> send(HealthServer server, String method) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + server.port() + "/health"))
                .method(method, HttpRequest.BodyPublishers.noBody()).build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Test
    @DisplayName("Перевірка працездатності: GET /health дає 200 і статус UP")
    void healthIsUp() throws Exception {
        HealthServer server = HealthServer.start(0);
        try {
            HttpResponse<String> response = send(server, "GET");
            assertEquals(200, response.statusCode());
            assertEquals("{\"status\":\"UP\"}", response.body());
        } finally {
            server.stop();
        }
    }

    @Test
    @DisplayName("Перевірка працездатності: POST /health відхиляється кодом 405")
    void postIsRejected() throws Exception {
        HealthServer server = HealthServer.start(0);
        try {
            assertEquals(405, send(server, "POST").statusCode());
        } finally {
            server.stop();
        }
    }
}
