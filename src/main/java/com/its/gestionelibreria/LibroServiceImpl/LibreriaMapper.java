package com.its.gestionelibreria.LibroServiceImpl;

import com.its.gestionelibreria.dto.LibreriaDto;
import com.its.gestionelibreria.entity.Libreria;

public class LibreriaMapper {

    public static LibreriaDto toDto(Libreria libro) {
        LibreriaDto dto = new LibreriaDto();
        dto.setId(libro.getId());
        dto.setTitolo(libro.getTitolo());
        dto.setAutore(libro.getAutore());
        dto.setIsbn(libro.getIsbn());
        dto.setAnnoPubblicazione(libro.getAnnoPubblicazione());
        dto.setPrezzo(libro.getPrezzo());
        return dto;
    }

    public static Libreria toEntity(LibreriaDto dto) {
        Libreria libro = new Libreria();
        libro.setId(dto.getId());
        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());
        return libro;
    }
}

