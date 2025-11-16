package entities;

public class Cours {
    private int id;
    private String libelle;
    private int credits;
    private Enseignant enseignant;

    public Cours(int id, String libelle, int credits, Enseignant enseignant) {
        this.id = id;
        this.libelle = libelle;
        this.credits = credits;
        this.enseignant = enseignant;
    }

    public int getId() { return id; }
    public String getLibelle() { return libelle; }
    public int getCredits() { return credits; }
    public Enseignant getEnseignant() { return enseignant; }
}