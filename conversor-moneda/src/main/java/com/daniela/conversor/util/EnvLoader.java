package com.daniela.conversor.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class EnvLoader {

    private EnvLoader() {
    }

    public static String getApiKey() {
        String apiKey = System.getenv("EXCHANGE_API_KEY");
        if (apiKey != null && !apiKey.isBlank()) {
            return apiKey.trim();
        }

        Path envPath = Path.of(".env");
        if (Files.exists(envPath)) {
            try (BufferedReader reader = Files.newBufferedReader(envPath)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("EXCHANGE_API_KEY=")) {
                        return line.substring("EXCHANGE_API_KEY=".length()).trim();
                    }
                }
            } catch (IOException e) {
                throw new IllegalStateException("No se pudo leer el archivo .env", e);
            }
        }

        throw new IllegalStateException(
                "No se encontró la API key. Define EXCHANGE_API_KEY como variable de entorno o en un archivo .env");
    }
}
