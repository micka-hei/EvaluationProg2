package entities;

import java.time.Instant;

public class HistoriqueNote {
    private double valeur;
    private Instant dateChangement;
    private String motif;

    public HistoriqueNote(double valeur, Instant dateChangement, String motif) {
        this.valeur = valeur;
        this.dateChangement = dateChangement;
        this.motif = motif;
    }

    public double getValeur() { return valeur; }
    public Instant getDateChangement() { return dateChangement; }
    public String getMotif() { return motif; }
}