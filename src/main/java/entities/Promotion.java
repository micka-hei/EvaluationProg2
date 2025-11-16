package entities;

import java.util.HashSet;
import java.util.Set;

public class Promotion {
    private int id;
    private String nom;
    private Set<String> groupes;

    public Promotion(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.groupes = new HashSet<>();
    }

    public void ajouterGroupe(String groupe) {
        groupes.add(groupe);
    }

    public void supprimerGroupe(String groupe) {
        groupes.remove(groupe);
    }

    public boolean contientGroupe(String groupe) {
        return groupes.contains(groupe);
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public Set<String> getGroupes() { return groupes; }
}