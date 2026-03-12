package com.literalura.view;

import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.service.CatalogoService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class MenuConsola {

    private final CatalogoService catalogoService;

    public MenuConsola(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public void mostrarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("------ LiterAlura ------");
            System.out.println("1 - Buscar libro por título");
            System.out.println("2 - Listar todos los libros buscados");
            System.out.println("3 - Listar libros por idioma");
            System.out.println("4 - Listar todos los autores");
            System.out.println("5 - Listar autores vivos en un año");
            System.out.println("6 - Mostrar cantidad de libros por idioma");
            System.out.println("7 - Mostrar top 10 libros más descargados");
            System.out.println("8 - Buscar autores por nombre");
            System.out.println("0 - Salir");
            System.out.print("Elige una opción: ");

            String entrada = scanner.nextLine();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intenta nuevamente.");
                continue;
            }

            switch (opcion) {
                case 1:
                    buscarLibro(scanner);
                    break;
                case 2:
                    listarLibros();
                    break;
                case 3:
                    listarLibrosPorIdioma(scanner);
                    break;
                case 4:
                    listarAutores();
                    break;
                case 5:
                    listarAutoresVivosEnAnio(scanner);
                    break;
                case 6:
                    mostrarCantidadLibrosPorIdioma(scanner);
                    break;
                case 7:
                    mostrarTop10Libros();
                    break;
                case 8:
                    buscarAutoresPorNombre(scanner);
                    break;
                case 0:
                    System.out.println("Saliendo de la aplicación.");
                    break;
                default:
                    System.out.println("Opción no reconocida. Intenta nuevamente.");
            }
        }
    }

    private void buscarLibro(Scanner scanner) {
        System.out.print("Escribe el título del libro: ");
        String titulo = scanner.nextLine();

        if (titulo == null || titulo.isBlank()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }

        Libro libro = catalogoService.buscarYGuardarLibroPorTitulo(titulo);

        if (libro == null) {
            System.out.println("No se encontró el libro.");
        } else {
            System.out.println("Libro encontrado:");
            System.out.println(libro);
        }
    }

    private void listarLibros() {
        List<Libro> libros = catalogoService.obtenerTodosLosLibros();

        if (libros.isEmpty()) {
            System.out.println("No hay libros buscados todavía.");
            return;
        }

        System.out.println("Libros buscados:");
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    private void listarLibrosPorIdioma(Scanner scanner) {
        System.out.print("Escribe el código del idioma (por ejemplo, en, es, fr): ");
        String idioma = scanner.nextLine();

        if (idioma == null || idioma.isBlank()) {
            System.out.println("El idioma no puede estar vacío.");
            return;
        }

        List<Libro> libros = catalogoService.obtenerLibrosPorIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros para ese idioma.");
            return;
        }

        System.out.println("Libros en el idioma " + idioma + ":");
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    private void listarAutores() {
        List<Autor> autores = catalogoService.obtenerTodosLosAutores();

        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados todavía.");
            return;
        }

        System.out.println("Autores registrados:");
        for (Autor autor : autores) {
            System.out.println(autor);
        }
    }

    private void listarAutoresVivosEnAnio(Scanner scanner) {
        System.out.print("Escribe el año para la búsqueda: ");
        String entrada = scanner.nextLine();

        Integer anio;
        try {
            anio = Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
            return;
        }

        List<Autor> autores = catalogoService.obtenerAutoresVivosEnAnio(anio);

        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
            return;
        }

        System.out.println("Autores vivos en el año " + anio + ":");
        for (Autor autor : autores) {
            System.out.println(autor);
        }
    }

    private void mostrarCantidadLibrosPorIdioma(Scanner scanner) {
        System.out.print("Escribe el código del idioma para contar los libros (por ejemplo, en, es): ");
        String idioma = scanner.nextLine();

        if (idioma == null || idioma.isBlank()) {
            System.out.println("El idioma no puede estar vacío.");
            return;
        }

        long cantidad = catalogoService.contarLibrosPorIdioma(idioma);
        System.out.println("Cantidad de libros en el idioma " + idioma + ": " + cantidad);
    }

    private void mostrarTop10Libros() {
        List<Libro> libros = catalogoService.obtenerTop10LibrosMasDescargados();

        if (libros.isEmpty()) {
            System.out.println("No hay libros guardados para mostrar el top 10.");
            return;
        }

        System.out.println("Top 10 libros más descargados:");
        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    private void buscarAutoresPorNombre(Scanner scanner) {
        System.out.print("Escribe parte del nombre del autor: ");
        String nombre = scanner.nextLine();

        if (nombre == null || nombre.isBlank()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        List<Autor> autores = catalogoService.buscarAutoresPorNombre(nombre);

        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores con ese nombre.");
            return;
        }

        System.out.println("Autores encontrados:");
        for (Autor autor : autores) {
            System.out.println(autor);
        }
    }
}

