package com.conversor.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateService {

    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    // Intentamos obtener la API KEY desde variable de entorno EXCHANGE_API_KEY o propiedad system -DEXCHANGE_API_KEY
    private final String apiKey;

    public ExchangeRateService() {
        String env = System.getenv("EXCHANGE_API_KEY");
        String prop = System.getProperty("EXCHANGE_API_KEY");
        apiKey = (env != null && !env.isBlank()) ? env : (prop != null ? prop : "");
        if (apiKey.isBlank()) {
            System.err.println("Advertencia: No se encontró EXCHANGE_API_KEY en variables de entorno ni en -DEXCHANGE_API_KEY.");
        }
    }

    public String getRates(String baseCurrency) throws IOException, InterruptedException {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("API key no configurada. Configure EXCHANGE_API_KEY.");
        }

        String url = BASE_URL + apiKey + "/latest/" + baseCurrency;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Respuesta no OK de la API: " + response.statusCode() + " -> " + response.body());
        }

        return response.body();
    }
}
