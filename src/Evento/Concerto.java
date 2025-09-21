package Evento;
import Evento.Exceptions.DataNonValidaException;
import Evento.Exceptions.PostiNonValidiException;
import Evento.Exceptions.PrenotazioneNonValidaException;
import Evento.Exceptions.PrezzoNonValidoException;
import Evento.Exceptions.TitoloNonValidoException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Concerto extends Evento {

    // Attributi
    private LocalTime ora;
    private double prezzo;


    // Costruttore
    public Concerto(String titolo, LocalDate data, int numeroPostiTotali, LocalTime ora, double prezzo) throws DataNonValidaException, PostiNonValidiException, TitoloNonValidoException, PrezzoNonValidoException{
        super(titolo, data, numeroPostiTotali);
        if (prezzo <= 0) {
            throw new PrezzoNonValidoException(prezzo);
        }
        this.ora = ora;
        this.prezzo = prezzo;
    }


    // Getters
    public LocalTime getOra() {
        return ora;
    }
    public double getPrezzo() {
        return prezzo;
    }
    public String getOraFormattata() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        String oraFormattata = this.ora.format(formatter);
        return oraFormattata;
    }
    public String getPrezzoFormattato() {
        DecimalFormat formato = new DecimalFormat("##,###.00€");
        formato.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(java.util.Locale.ITALY));;
        String prezzoFormattato = formato.format(this.prezzo);
        return prezzoFormattato;
    }


    // Setters
    public void setOra(LocalTime ora) {
        this.ora = ora;
    }
    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }


    // Override
    @Override
    public String getDetails() {
        return "Titolo dell'evento = " + this.getTitolo() + "\nData dell'evento = " + this.getData() + "\nNumero posti totali = " + this.getNumeroPostiTotali() + "\nNumero totale di posti prenotati = " + this.getNumeroPostiPrenotati() + "\nOrario dell'evento = " + this.getOraFormattata() + "\nPrezzo per persona = " + this.getPrezzoFormattato();
    }

    @Override
    public void prenota() throws PrenotazioneNonValidaException {
        super.prenota();
        System.out.println("Costo della prenotazione = " + this.getPrezzoFormattato());
    }

    @Override
    public void prenotazioneMultipla(int posti) throws PrenotazioneNonValidaException {
        super.prenotazioneMultipla(posti);
        DecimalFormat formato = new DecimalFormat("##,###.00€");
        formato.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(java.util.Locale.ITALY));;
        String prezzoTotaleFormattato = formato.format(this.prezzo * posti);
        System.out.println("Costo totale della nuova prenotazione = " + prezzoTotaleFormattato);
    }

    @Override
    public String toString() {
        return "Data e Ora - Titolo - Prezzo per persona: " + super.getDataFormattata() + ", " + this.getOraFormattata() + " - " + super.getTitolo() + " - " + this.getPrezzoFormattato() + " pp.";
    }

}
