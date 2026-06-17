package com.its.gestionelibreria.error;

public class RisorseNonTrovataException extends RuntimeException {
    public RisorseNonTrovataException(String messaggio) {
        super(messaggio);
    }
}

