package Evento.Exceptions;

public class TitoloNonValidoException extends Exception{
    
    public TitoloNonValidoException(String titolo) {
        super("Il titolo inserito non è valido.\nTitolo inserito = " + titolo);
    }

}
