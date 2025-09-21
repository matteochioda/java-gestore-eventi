package Evento;
import Evento.Exceptions.DataNonValidaException;
import Evento.Exceptions.DisdettaNonValidaException;
import Evento.Exceptions.PostiNonValidiException;
import Evento.Exceptions.PrenotazioneNonValidaException;
import Evento.Exceptions.PrezzoNonValidoException;
import Evento.Exceptions.TitoloNonValidoException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws DataNonValidaException, PostiNonValidiException, TitoloNonValidoException, PrezzoNonValidoException {

        System.out.println();

        // EVENTO
        System.out.println("CREAZIONE DELL'EVENTO DA PARTE DELL'UTENTE \n");

        Scanner scan = new Scanner(System.in);

        // Creazione nuovo evento
            Evento e1 = null;
            Concerto c1 = null;

        try {
            
            try { 
                System.out.print("Inserisci il titolo dell'evento: ");
                String titolo = scan.nextLine();

                System.out.print("Inserisci la data dell'evento (yyyy-MM-dd): ");
                String inputData = scan.nextLine();
                LocalDate data = LocalDate.parse(inputData);

                System.out.print("Inserisci il numero di posti totali dell'evento: ");
                int postiTotali = scan.nextInt();

                System.out.println();

                e1 = new Evento(titolo, data, postiTotali);
                System.out.println("L'evento è stato creato con successo! Ecco i dettagli: \n" + e1.getDetails());

            } catch (DataNonValidaException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            } catch (PostiNonValidiException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            } catch (TitoloNonValidoException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            } 

            System.out.println();

            // Effettuare prenotazione
            System.out.print("Desideri effettuare una nuova prenotazione? Rispondi con \"si\" o \"no\": ");
            String rispostaUtente = scan.next();
            scan.nextLine();

            System.out.println();
            
            if (rispostaUtente.equalsIgnoreCase("si")) {
                System.out.print("Quanti posti desideri prenotare? ");
                int numeroPostiDaPrenotare = scan.nextInt();
                scan.nextLine();
                if (numeroPostiDaPrenotare == 1) {
                    try {
                    e1.prenota();
                    } catch (PrenotazioneNonValidaException exc) {
                    System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                    exc.printStackTrace();
                    }
                } else if (numeroPostiDaPrenotare > 1) {
                    try {
                    e1.prenotazioneMultipla(numeroPostiDaPrenotare);
                    } catch (PrenotazioneNonValidaException exc) {
                    System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                    exc.printStackTrace();
                    }
                } 
            } else if (rispostaUtente.equalsIgnoreCase("no")) {
                System.out.println("Non è stata effettuata alcuna prenotazione.\nNumero totale di posti prenotati = " + e1.getNumeroPostiPrenotati() + "\nNumero totale di posti disponibili = " + (e1.getNumeroPostiTotali() - e1.getNumeroPostiPrenotati()));
            }

            System.out.println();

            // Disdire prenotazione
            if (e1.getNumeroPostiPrenotati() > 0) {
                System.out.print("Desideri disdire la prenotazione di uno o più posti? Rispondi con \"si\" o \"no\": ");
                rispostaUtente = scan.next();
                scan.nextLine();

                System.out.println();
                
                if (rispostaUtente.equalsIgnoreCase("si")) {
                    System.out.print("Quanti posti desideri disdire? ");
                    int numeroPostiDaDisdire = scan.nextInt();
                    scan.nextLine();
                    if (numeroPostiDaDisdire == 1) {
                        try {
                        e1.disdici();
                        } catch (DisdettaNonValidaException exc) {
                        System.err.println("Errore nella disdetta: " + exc.getMessage() + "\n↓");
                        exc.printStackTrace();
                        }
                    } else if (numeroPostiDaDisdire > 1) {
                        try {
                        e1.disdettaMultipla(numeroPostiDaDisdire);
                        } catch (DisdettaNonValidaException exc) {
                        System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                        exc.printStackTrace();
                        }
                    }
                    } else if (rispostaUtente.equalsIgnoreCase("no")) {
                    System.out.println("Ottimo! " + e1.getTitolo() + " ti aspetta!");
                }
            }

            System.out.println();

            // to String
            System.out.println("Data e titolo dell'evento: " + e1.toString());

            System.out.println("\n\n");



            // CONCERTO

            System.out.println("Clicca il pulsante \"invio\" e verrà creato un evento concerto: ");
            scan.nextLine();

            System.out.println();

            System.out.println("CREAZIONE DEL CONCERTO \n");

            // Creazione nuovo concerto
            System.out.println("Creazione di un nuovo evento concerto:");

            try { 
                c1 = new Concerto("Concerto Green Day", LocalDate.of(2026, 12, 23), 40000, LocalTime.of(21, 30), 60);
                System.out.println("L'evento \"" + c1.getTitolo() + "\" è stato creato con successo! Ecco i dettagli: \n" + c1.getDetails());
            } catch (DataNonValidaException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            } catch (PostiNonValidiException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            } catch (PrezzoNonValidoException exc) {
                System.err.println("Errore nella creazione dell'evento: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
                throw exc;
            }

            System.out.println();

            // Prenotazione di un posto
            System.out.println("Prenotazione di un posto:");

            try {
                c1.prenota();
            } catch (PrenotazioneNonValidaException exc) {
                System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
            }

            System.out.println();
            
            // Prenotazione multipla
            System.out.println("Prenotazione di più posti:");

            try {
                c1.prenotazioneMultipla(5);
            } catch (PrenotazioneNonValidaException exc) {
                System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
            }

            System.out.println();

            // Disdetta di un posto
            System.out.println("Disdetta di un posto:");

            try {
                c1.disdici();
            } catch (DisdettaNonValidaException exc) {
                System.err.println("Errore nella disdetta: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
            }

            System.out.println();
                
            // Disdetta multipla
            System.out.println("Disdetta di più posti:");

            try {
                c1.disdettaMultipla(2);
            } catch (DisdettaNonValidaException exc) {
                System.err.println("Errore nella prenotazione: " + exc.getMessage() + "\n↓");
                exc.printStackTrace();
            }

            System.out.println();

            // Stampa dettagli concerto
            System.out.println("Stampa dei dettagli del concerto:");
            System.out.println(c1.toString());

            System.out.println("\n\n");

        

            // PROGRAMMA EVENTI
            System.out.println("Clicca il pulsante \"invio\" e verrà creato un programma eventi: ");
            scan.nextLine();

            System.out.println();

            System.out.println("PROGRAMMA EVENTI \n");
        
            // Creazione programma eventi
            ProgrammaEventi p1 = new ProgrammaEventi("Programma Eventi").addEvento(e1).addEvento(c1);

            System.out.println(p1);

            // Stampa eventi in data
            System.out.println("Eventi in data 12 dicembre 2027: " + p1.stampaEventiInData(LocalDate.of(2027, 12, 12)));

            System.out.println();

            // Stampa eventi ordinati
            System.out.println("Eventi in ordine di data:");
            p1.stampaEventiOrdinati();

        } finally {
            scan.close();
        }

        System.out.println("\n\n");

        


        // Lettura dati dell'evento con attraverso getters
        // System.out.println("Hai richiamato il titolo dell'evento: " + e1.getTitolo());
        // System.out.println("Hai richiamato la data dell'evento: " + e1.getData());
        // System.out.println("Hai richiamato il numero di posti totali = " + e1.getNumeroPostiTotali());
        // System.out.println("Hai richiamato il numero di posti prenotati = " + e1.getNumeroPostiPrenotati());

        // Modifica data dell'evento attraverso setter
        // try {
        //     e1.setData(LocalDate.of(2026, 01, 25));
        //     System.out.println("La data dell'evento è stata modificata con successo.\nNuova data dell'evento: " + e1.getData());
        // } catch (DataNonValidaException ex) {
        //     System.err.println("Errore nella modifica della data dell'evento = " + ex.getMessage() + "\n↓");
        //     throw ex;
        // }
    }

}
