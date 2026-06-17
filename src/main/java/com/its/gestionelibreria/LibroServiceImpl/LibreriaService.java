package com.its.gestionelibreria.LibroServiceImpl;

import com.its.gestionelibreria.dto.LibreriaDto;

import java.util.List;

public interface LibreriaService {

    LibreriaDto salvaLibro(LibreriaDto dto);
    LibreriaDto trovaPerId(Long id);
    List<LibreriaDto> trovaTutti();
    List<LibreriaDto> cercaPerTitolo(String titolo);
    List<LibreriaDto> cercaPerAutore(String autore);
    LibreriaDto cercaPerIsbn(String isbn);
    LibreriaDto aggiorna(Long id, LibreriaDto dto);
    void elimina(Long id);
}
