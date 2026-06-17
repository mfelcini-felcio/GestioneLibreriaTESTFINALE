package com.its.gestionelibreria.controller;

import com.its.gestionelibreria.entity.Libreria;
import com.its.gestionelibreria.repository.LibreriaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libri")
public class LibreriaController {

    private final LibreriaRepository repository;

    public LibreriaController(LibreriaRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public List<Libreria> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Libreria getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }


    @GetMapping("/titolo")
    public List<Libreria> cercaPerTitolo(@RequestParam String titolo) {
        return repository.findByTitoloContainingIgnoreCase(titolo);
    }


    @GetMapping("/autore")
    public List<Libreria> cercaPerAutore(@RequestParam String autore) {
        return repository.findByAutoreContainingIgnoreCase(autore);
    }


    @GetMapping("/isbn")
    public List<Libreria> cercaPerIsbn(@RequestParam String isbn) {
        return repository.findByIsbn(isbn);
    }


    @PostMapping
    public Libreria creaLibro(@RequestBody Libreria libro) {
        return repository.save(libro);
    }


    @PutMapping("/{id}")
    public Libreria aggiornaLibro(@PathVariable Long id,
                                  @RequestBody Libreria libroAggiornato) {

        Libreria libro = repository.findById(id).orElse(null);

        if (libro != null) {
            libro.setTitolo(libroAggiornato.getTitolo());
            libro.setAutore(libroAggiornato.getAutore());
            libro.setIsbn(libroAggiornato.getIsbn());
            libro.setAnnoPubblicazione(libroAggiornato.getAnnoPubblicazione());
            libro.setPrezzo(libroAggiornato.getPrezzo());

            return repository.save(libro);
        }
        return libro;
    }
}





