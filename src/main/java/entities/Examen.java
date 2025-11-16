package entities;

import java.time.LocalDateTime;

public class Examen {
    private int id;
    private String titre;
    private Cours cours;
    private LocalDateTime dateHeureExamen;
    private int coefficient;

    public Examen(int id, String titre, Cours cours, LocalDateTime dateHeureExamen, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeureExamen = dateHeureExamen;
        this.coefficient = coefficient;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public Cours getCours() { return cours; }
    public LocalDateTime getDateHeureExamen() { return dateHeureExamen; }
    public int getCoefficient() { return coefficient; }
}