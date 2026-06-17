package com.its.gestionelibreria.error;


import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RisorseNonTrovataException.class)
    public ErroreResponse gestisciNotFound(RisorseNonTrovataException ex) {
        return new ErroreResponse(ex.getMessage());
    }

    @ExceptionHandler(ErroreValidazioneException.class)
    public ErroreResponse gestisciValidazione(ErroreValidazioneException ex) {
        return new ErroreResponse(ex.getMessage());
    }
}
