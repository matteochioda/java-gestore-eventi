package Evento.Exceptions;
import java.time.LocalDate;

public class DataNonValidaException extends Exception {
    
    public DataNonValidaException(LocalDate data) {
        super("La data inserita è già passata.\nData inserita = " + data);
    }

}
