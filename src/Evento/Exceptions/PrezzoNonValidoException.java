package Evento.Exceptions;

public class PrezzoNonValidoException extends Exception {
    
    public PrezzoNonValidoException(double prezzo) {
        super("Il prezzo inserito non è valido.\nPrezzo inserito = " + prezzo);
    }

}
