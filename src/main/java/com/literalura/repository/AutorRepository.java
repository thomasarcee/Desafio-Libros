package com.literalura.repository;

import com.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    List<Autor> findByNombreContainingIgnoreCase(String nombre);

    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(Integer anioNacimiento, Integer anioFallecimiento);

    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(Integer anioNacimiento);
}

