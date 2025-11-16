package services;

import entities.*;
import java.time.Instant;
import java.util.List;

public class ServiceNotes {
    private List<Note> notes;

    public ServiceNotes(List<Note> notes) {
        this.notes = notes;
    }

    public double getNoteExamen(Examen examen, Etudiant etudiant, Instant t) {
        for (Note note : notes) {
            if (note.getExamen().equals(examen) && note.getEtudiant().equals(etudiant)) {
                return note.getNoteAuMoment(t);
            }
        }
        return 0.0;
    }

    public double getNoteCours(Cours cours, Etudiant etudiant, Instant t) {
        double totalNotesPonderees = 0.0;
        int totalCoefficients = 0;

        for (Note note : notes) {
            if (note.getEtudiant().equals(etudiant) &&
                    note.getExamen().getCours().equals(cours)) {

                double noteExamen = note.getNoteAuMoment(t);
                int coefficient = note.getExamen().getCoefficient();

                totalNotesPonderees += noteExamen * coefficient;
                totalCoefficients += coefficient;
            }
        }

        return totalCoefficients > 0 ? totalNotesPonderees / totalCoefficients : 0.0;
    }
}