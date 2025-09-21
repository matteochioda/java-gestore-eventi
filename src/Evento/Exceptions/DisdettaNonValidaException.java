package Evento.Exceptions;

public class DisdettaNonValidaException extends Exception {
    
    public DisdettaNonValidaException () {
        super("Impossibile disdire, non ci sono sufficienti prenotazioni attive.");
    }

}
