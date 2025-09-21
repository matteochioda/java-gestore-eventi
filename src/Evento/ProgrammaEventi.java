package Evento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProgrammaEventi {

    // Attributi
    private String titolo;
    private ArrayList<Evento> eventi;

    // Costruttore
    public ProgrammaEventi(String titolo) {
        this.titolo = titolo;
        this.eventi = new ArrayList<>();
    }

    // Metodi
    public ProgrammaEventi addEvento(Evento evento) {
        eventi.add(evento);
        return this;
    }

    public ProgrammaEventi removeEvento(Evento evento) {
        eventi.remove(evento);
        return this;
    }

    public ProgrammaEventi removeTuttiEventi() {
        eventi.clear(); 
        return this;
    }

    public List<Evento> stampaEventiInData(LocalDate data) {
        List<Evento> risultati = new ArrayList<>();
        for (Evento e : eventi) {
            if (e.getData().equals(data)) {
                risultati.add(e);
            }
        }
        return risultati;
    }

    public void stampaEventiOrdinati() {
        Collections.sort(eventi);
        for (Evento e : eventi) {
            System.out.println(e.getData() + " - " + e.getTitolo());
        }
    }

    // Override
    @Override
    public String toString() {
        String risultato = "Programma: " + titolo + "\n";
        for (Evento e : eventi) {
            risultato = risultato + e.getData() + " - " + e.getTitolo() + "\n"; 
        }
        return risultato;
    }

}
