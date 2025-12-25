package br.com.gustavokenzo.literAlura.infra.client;

import br.com.gustavokenzo.literAlura.infra.dto.GutendexApiDTO;
import br.com.gustavokenzo.literAlura.infra.http.HttpClientAdapter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URLEncoder;

public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books/";
    private final HttpClientAdapter client = new HttpClientAdapter();
    private final ObjectMapper mapper = new ObjectMapper();

    public GutendexApiDTO search(String book) throws IOException {
        String url = BASE_URL + "?search=" + URLEncoder.encode(book);
        String json = client.get(url);
        return mapper.readValue(json, GutendexApiDTO.class);
    }
}
