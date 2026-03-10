package com.daniela.conversor.service;

import com.daniela.conversor.model.CurrencyConversionResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ExchangeRateService {
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6";

    private final String apiKey;
    private final HttpClient httpClient;
    private final Gson gson;

    public ExchangeRateService(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public CurrencyConversionResponse convert(String from, String to, double amount) {
        validateAmount(amount);
        String normalizedFrom = normalizeCode(from);
        String normalizedTo = normalizeCode(to);

        String url = String.format(
                "%s/%s/pair/%s/%s/%s",
                BASE_URL,
                encode(apiKey),
                encode(normalizedFrom),
                encode(normalizedTo),
                encode(String.valueOf(amount))
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IllegalStateException("La API respondió con estado HTTP " + response.statusCode());
            }

            CurrencyConversionResponse conversion = gson.fromJson(response.body(), CurrencyConversionResponse.class);
            if (conversion == null) {
                throw new IllegalStateException("La respuesta de la API está vacía o no se pudo interpretar.");
            }

            if (!"success".equalsIgnoreCase(conversion.getResult())) {
                throw new IllegalStateException("Error de la API: " + conversion.getErrorType());
            }

            return conversion;
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo conectar con la API de tipo de cambio.", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La consulta a la API fue interrumpida.", e);
        }
    }

    private static String normalizeCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("El código de moneda no puede estar vacío.");
        }
        return code.trim().toUpperCase();
    }

    private static void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
