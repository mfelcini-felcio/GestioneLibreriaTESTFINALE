package com.its.gestionelibreria.serviceimpl;

import com.its.gestionelibreria.LibroServiceImpl.LibreriaMapper;
import com.its.gestionelibreria.dto.LibreriaDto;
import com.its.gestionelibreria.entity.Libreria;
import com.its.gestionelibreria.error.RisorseNonTrovataException;
import com.its.gestionelibreria.repository.LibreriaRepository;
import com.its.gestionelibreria.service.LibreriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibreriaServiceImpl implements LibreriaService {

    private final LibreriaRepository repository;

    public LibreriaServiceImpl(LibreriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public LibreriaDto salvaLibro(LibreriaDto dto) {
        Libreria libro = LibreriaMapper.toEntity(dto);
        return LibreriaMapper.toDto(repository.save(libro));
    }



    @Override
    public LibreriaDto trovaPerId(Long id) {
        Libreria libro = repository.findById(id)
                .orElseThrow(() -> new RisorseNonTrovataException("Libro non trovato"));
        return LibreriaMapper.toDto(libro);
    }

    @Override
    public List<LibreriaDto> trovaTutti() {
        return repository.findAll()
                .stream()
                .map(LibreriaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LibreriaDto> cercaPerTitolo(String titolo) {
        return repository.findByTitoloContainingIgnoreCase(titolo)
                .stream()
                .map(LibreriaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LibreriaDto> cercaPerAutore(String autore) {
        return repository.findByAutoreContainingIgnoreCase(autore)
                .stream()
                .map(LibreriaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LibreriaDto cercaPerIsbn(String isbn) {
        Libreria libro = repository.findByIsbn(isbn);
        if (libro == null) {
            throw new RisorseNonTrovataException("ISBN non trovato");
        }
        return LibreriaMapper.toDto(libro);
    }

    @Override
    public LibreriaDto aggiorna(Long id, LibreriaDto dto) {
        Libreria libro = repository.findById(id)
                .orElseThrow(() -> new RisorseNonTrovataException("Libro non trovato"));

        libro.setTitolo(dto.getTitolo());
        libro.setAutore(dto.getAutore());
        libro.setIsbn(dto.getIsbn());
        libro.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libro.setPrezzo(dto.getPrezzo());

        return LibreriaMapper.toDto(repository.save(libro));
    }

    @Override
    public void elimina(Long id) {
        repository.deleteById(id);
    }
}
