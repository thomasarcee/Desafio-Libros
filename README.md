# LiterAlura

Catálogo de libros que consume la API Gutendex (Project Gutenberg), persiste datos en PostgreSQL y ofrece un menú por consola.

## Requisitos

- Java 17+
- Maven 4+
- PostgreSQL 16+

## Configuración

1. Crear la base de datos en PostgreSQL:
   ```sql
   CREATE DATABASE literalura;
   ```

2. En `src/main/resources/application.properties` ajustar si hace falta:
   - `spring.datasource.url`
   - `spring.datasource.username`
   - `spring.datasource.password`

## Ejecución

Desde la raíz del proyecto:

```bash
mvn spring-boot:run
```

O desde el IDE: ejecutar la clase `LiteraluraApplication`.

## Funcionalidades

- Buscar libro por título (API Gutendex)
- Listar todos los libros guardados
- Listar libros por idioma
- Listar todos los autores
- Listar autores vivos en un año determinado
- Mostrar cantidad de libros por idioma
- Top 10 libros más descargados
- Buscar autores por nombre

## Tecnologías

- Java 17
- Spring Boot 3.2.3
- Spring Data JPA
- PostgreSQL
- Jackson (JSON)
- HttpClient (API Gutendex)
