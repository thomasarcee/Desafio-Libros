package com.literalura.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.service.dto.ApiResponse;
import com.literalura.service.dto.BookDto;
import com.literalura.service.dto.PersonDto;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class GutendexClient {

    private static final String BASE_URL = "https://gutendex.com/books";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GutendexClient() {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
    }

    public Libro buscarLibroPorTitulo(String titulo) {
        String url = BASE_URL + "?search=" + URLEncoder.encode(titulo, StandardCharsets.UTF_8);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return convertirPrimerResultado(response.body());
            } else {
                System.out.println("Error al llamar a la API. Código: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Error al realizar la solicitud: " + e.getMessage());
        }

        return null;
    }

    private Libro convertirPrimerResultado(String json) {
        try {
            ApiResponse apiResponse = objectMapper.readValue(json, ApiResponse.class);
            List<BookDto> libros = apiResponse.getResults();

            if (libros == null || libros.isEmpty()) {
                System.out.println("No se encontraron libros para este título.");
                return null;
            }

            BookDto bookDto = libros.get(0);

            Autor autor = null;
            List<PersonDto> autoresDto = bookDto.getAuthors();
            if (autoresDto != null && !autoresDto.isEmpty()) {
                PersonDto personDto = autoresDto.get(0);
                autor = new Autor(
                        personDto.getName(),
                        personDto.getBirthYear(),
                        personDto.getDeathYear()
                );
            }

            String idioma = null;
            List<String> idiomas = bookDto.getLanguages();
            if (idiomas != null && !idiomas.isEmpty()) {
                idioma = idiomas.get(0);
            }

            return new Libro(
                    bookDto.getTitle(),
                    autor,
                    idioma,
                    bookDto.getDownloadCount()
            );
        } catch (IOException e) {
            System.out.println("Error al leer la respuesta JSON: " + e.getMessage());
            return null;
        }
    }
}

