package Evento.Exceptions;

public class PrenotazioneNonValidaException extends Exception {
    
    public PrenotazioneNonValidaException() {
        super("Impossibile prenotare, non ci sono posti disponibili sufficienti.");
    }

}
