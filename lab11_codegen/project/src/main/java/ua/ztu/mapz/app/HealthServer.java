package ua.ztu.mapz.app;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Інфраструктурна перевірка працездатності контейнера «Сервер вебзастосунку»
 * з models/Лаб9_діаграма_контейнерів.puml. Лише GET /health, без залежностей понад JDK.
 * Доменний код (пакет learning) про цей клас не знає.
 */
public final class HealthServer {
    private static final byte[] BODY = "{\"status\":\"UP\"}".getBytes(StandardCharsets.UTF_8);

    private final HttpServer server;

    private HealthServer(HttpServer server) {
        this.server = server;
    }

    /** Запускає сервер; порт 0 означає вільний порт (для тестів). */
    public static HealthServer start(int port) throws IOException {
        HttpServer http = HttpServer.create(new InetSocketAddress(port), 0);
        http.createContext("/health", exchange -> {
            if (!"GET".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            }
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(200, BODY.length);
            try (var out = exchange.getResponseBody()) {
                out.write(BODY);
            }
        });
        http.start();
        return new HealthServer(http);
    }

    public int port() {
        return server.getAddress().getPort();
    }

    public void stop() {
        server.stop(0);
    }
}
