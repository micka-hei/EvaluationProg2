package entities;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Note {
    private int id;
    private Etudiant etudiant;
    private Examen examen;
    private List<HistoriqueNote> historique;

    public Note(int id, Etudiant etudiant, Examen examen, double valeurInitiale, String motifInitial) {
        this.id = id;
        this.etudiant = etudiant;
        this.examen = examen;
        this.historique = new ArrayList<>();
        ajouterChangementNote(valeurInitiale, motifInitial);
    }

    public void ajouterChangementNote(double valeur, String motif) {
        HistoriqueNote historiqueNote = new HistoriqueNote(valeur, Instant.now(), motif);
        historique.add(historiqueNote);
    }

    public double getNoteAuMoment(Instant moment) {
        HistoriqueNote dernierAuMoment = null;
        for (HistoriqueNote hn : historique) {
            if (!hn.getDateChangement().isAfter(moment) &&
                    (dernierAuMoment == null || hn.getDateChangement().isAfter(dernierAuMoment.getDateChangement()))) {
                dernierAuMoment = hn;
            }
        }
        return dernierAuMoment != null ? dernierAuMoment.getValeur() : 0.0;
    }

    public int getId() { return id; }
    public Etudiant getEtudiant() { return etudiant; }
    public Examen getExamen() { return examen; }
    public List<HistoriqueNote> getHistorique() { return historique; }
}