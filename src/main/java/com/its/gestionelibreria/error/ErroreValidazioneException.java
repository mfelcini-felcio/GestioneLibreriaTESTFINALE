package com.its.gestionelibreria.error;

public class ErroreValidazioneException extends RuntimeException {
    public ErroreValidazioneException(String messaggio) {
        super(messaggio);
    }
}

