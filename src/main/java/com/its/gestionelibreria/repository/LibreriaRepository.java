package com.its.gestionelibreria.repository;

import com.its.gestionelibreria.entity.Libreria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibreriaRepository extends JpaRepository<Libreria, Long> {

    List<Libreria> findByTitoloContainingIgnoreCase(String titolo);

    List<Libreria> findByAutoreContainingIgnoreCase(String autore);

    Libreria findByIsbn(String isbn);

}
