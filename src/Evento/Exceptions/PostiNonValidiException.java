package Evento.Exceptions;

public class PostiNonValidiException extends Exception {
    
    public PostiNonValidiException(int posti) {
        super("Il numero di posti totali inseriti non è valido.\nNumero di posti inseriti = " + posti);
    }

}
