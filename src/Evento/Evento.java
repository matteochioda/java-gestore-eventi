package Evento;
import Evento.Exceptions.DataNonValidaException;
import Evento.Exceptions.DisdettaNonValidaException;
import Evento.Exceptions.PostiNonValidiException;
import Evento.Exceptions.PrenotazioneNonValidaException;
import Evento.Exceptions.TitoloNonValidoException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Evento implements Comparable<Evento> {
    
    // Attributi
    private String titolo;
    private LocalDate data;
    private int numeroPostiTotali;
    private int numeroPostiPrenotati;


    // Costruttori
    public Evento(String titolo, LocalDate data, int numeroPostiTotali) throws DataNonValidaException, PostiNonValidiException, TitoloNonValidoException {
        if (data.isBefore(LocalDate.now())) {
            throw new DataNonValidaException(data);
        } else if (numeroPostiTotali <= 0) {
            throw new PostiNonValidiException(numeroPostiTotali);
        } else if (titolo == null || titolo.isBlank()) {
            throw new TitoloNonValidoException(titolo);
        }
        this.titolo = titolo;
        this.data = data;
        this.numeroPostiTotali = numeroPostiTotali;
        this.numeroPostiPrenotati = 0;
    }


    // Metodi
    public void prenota() throws PrenotazioneNonValidaException {
        if (numeroPostiPrenotati == numeroPostiTotali) {
            throw new PrenotazioneNonValidaException();
        }
        this.numeroPostiPrenotati ++;
        System.out.println("La prenotazione è andata a buon fine!\nNumero totale di posti prenotati = " + this.numeroPostiPrenotati + "\nNumero totale di posti ancora disponibili = " + (this.numeroPostiTotali - this.numeroPostiPrenotati));
    }

    public void prenotazioneMultipla(int posti) throws PrenotazioneNonValidaException {
        if (posti == 0 || posti > this.numeroPostiTotali - this.numeroPostiPrenotati) {
            throw new PrenotazioneNonValidaException();
        }
        this.numeroPostiPrenotati += posti;
        System.out.println("La prenotazione di " + posti + " posti è andata a buon fine!\nNumero totale di posti prenotati = " + this.numeroPostiPrenotati + "\nNumero totale di posti ancora disponibili = " + (this.numeroPostiTotali - this.numeroPostiPrenotati));
    }

    public void disdici() throws DisdettaNonValidaException {
        if (numeroPostiPrenotati == 0) {
            throw new DisdettaNonValidaException();
        }
        this.numeroPostiPrenotati --;
        System.out.println("Hai disdetto con successo la prenotazione di un posto.\nNumero totale di posti prenotati = " + this.numeroPostiPrenotati + "\nNumero totale di posti ancora disponibili = " + getPostiDisponibili());
    }

    public void disdettaMultipla(int posti) throws DisdettaNonValidaException {
        if (this.numeroPostiPrenotati == 0 || posti > this.numeroPostiPrenotati) {
            throw new DisdettaNonValidaException();
        }
        this.numeroPostiPrenotati -= posti;
        System.out.println("Hai disdetto con successo " + posti + " posti.\nNumero totale di posti prenotati = " + this.numeroPostiPrenotati + "\nNumero totale di posti ancora disponibili = " + getPostiDisponibili());
    }


    // Getters
    public String getTitolo() {
        return titolo;
    }
    public LocalDate getData() {
        return data;
    }
    public int getNumeroPostiTotali() {
        return numeroPostiTotali;
    }
    public int getNumeroPostiPrenotati() {
        return numeroPostiPrenotati;
    }
    public String getDataFormattata() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy");
        String dataFormattata = this.data.format(formatter);
        return dataFormattata;
    }
    public int getPostiDisponibili() {
        return numeroPostiTotali - numeroPostiPrenotati;
    }
    public String getDetails() {
        return "Titolo dell'evento = " + this.titolo + "\nData dell'evento = " + this.data + "\nNumero posti totali = "
        + this.numeroPostiTotali + "\nNumero totale di posti prenotati = " + this.numeroPostiPrenotati;
    }


    // Setters
    public void setTitolo(String titolo) throws TitoloNonValidoException{
        if (titolo == null || titolo.isBlank()) {
            throw new TitoloNonValidoException(titolo);
        }
        this.titolo = titolo;
    }
    public void setData(LocalDate data) throws DataNonValidaException {
        if (data.isBefore(LocalDate.now())) {
            throw new DataNonValidaException(data);
        }
        this.data = data;
    }    


    // Override
    @Override
    public String toString() {
        return this.getDataFormattata() + " - " + this.titolo;
    }

    @Override
    public int compareTo(Evento altroEvento) {
        return this.data.compareTo(altroEvento.data);
    }

}
