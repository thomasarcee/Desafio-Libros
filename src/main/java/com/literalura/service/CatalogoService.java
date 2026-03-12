package com.literalura.service;

import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.repository.AutorRepository;
import com.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogoService {

    private final GutendexClient gutendexClient;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public CatalogoService(GutendexClient gutendexClient,
                           LibroRepository libroRepository,
                           AutorRepository autorRepository) {
        this.gutendexClient = gutendexClient;
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public Libro buscarYGuardarLibroPorTitulo(String titulo) {
        Libro libro = gutendexClient.buscarLibroPorTitulo(titulo);
        if (libro == null) {
            return null;
        }

        Autor autor = libro.getAutor();
        if (autor != null) {
            autor = autorRepository.save(autor);
            libro.setAutor(autor);
        }

        return libroRepository.save(libro);
    }

    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    public List<Libro> obtenerLibrosPorIdioma(String idioma) {
        if (idioma == null || idioma.isBlank()) {
            return new ArrayList<>();
        }
        return libroRepository.findByIdiomaIgnoreCase(idioma);
    }

    public long contarLibrosPorIdioma(String idioma) {
        if (idioma == null || idioma.isBlank()) {
            return 0;
        }
        return libroRepository.countByIdiomaIgnoreCase(idioma);
    }

    public List<Autor> obtenerTodosLosAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> obtenerAutoresVivosEnAnio(Integer anio) {
        if (anio == null) {
            return new ArrayList<>();
        }

        List<Autor> autores = new ArrayList<>();
        autores.addAll(autorRepository
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anio, anio));
        autores.addAll(autorRepository
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(anio));
        return autores;
    }

    public List<Libro> obtenerTop10LibrosMasDescargados() {
        return libroRepository.findTop10ByOrderByNumeroDescargasDesc();
    }

    public List<Autor> buscarAutoresPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return new ArrayList<>();
        }
        return autorRepository.findByNombreContainingIgnoreCase(nombre);
    }
}

