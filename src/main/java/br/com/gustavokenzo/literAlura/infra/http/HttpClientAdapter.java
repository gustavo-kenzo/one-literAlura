package br.com.gustavokenzo.literAlura.infra.http;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientAdapter {
    private final HttpClient client = HttpClient.newHttpClient();

    public String get(String url) throws IOException {
        if (url == null || url.isBlank())
            throw new IllegalStateException("URL should not be empty!");

        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).GET().build();
        HttpResponse<String> response;

        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException("Error connecting to Gutenvex API");
        } catch (InterruptedException e) {
            throw new RuntimeException("Request was interrupted:" + e.getMessage());
        }

        if (response.statusCode() != 200)
            throw new IOException("HTTP " + response.statusCode() + ": " + response.body());

        return response.body();
    }
}
