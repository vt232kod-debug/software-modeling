package ua.ztu.mapz.app;

import java.io.IOException;

/** Точка входу контейнера: порт зі змінної середовища PORT (типово 8080). */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) throws IOException {
        String raw = System.getenv().getOrDefault("PORT", "8080");
        int port = Integer.parseInt(raw);
        HealthServer server = HealthServer.start(port);
        Runtime.getRuntime().addShutdownHook(new Thread(server::stop));
        System.out.println("Сервер запущено, GET /health на порту " + server.port());
    }
}
