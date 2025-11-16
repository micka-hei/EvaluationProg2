import entities.*;
import org.junit.jupiter.api.Nested;
import services.ServiceNotes;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public static void main(String[] args) {
    @Nested
    class TestServiceNotes {

        @Test
        void testGetNoteExamen() {
            Enseignant enseignant = new Enseignant(1, "Dupont", "Pierre",
                    LocalDate.of(1980, 5, 15), "p.dupont@ecole.com", "0123456789", "Back-end");

            Tuteur tuteur = new Tuteur(1, "Martin", "Sophie",
                    LocalDate.of(1975, 3, 20), "s.martin@email.com", "0987654321", "Mère");

            Etudiant etudiant = new Etudiant(1, "Martin", "Jean",
                    LocalDate.of(2005, 8, 10), "j.martin@etudiant.com", "0112233445", "Groupe A", tuteur);

            Cours cours = new Cours(1, "PROG1", 5, enseignant);

            Examen examen = new Examen(1, "Examen Final PROG1", cours,
                    LocalDateTime.of(2024, 6, 15, 9, 0), 2);

            Note note = new Note(1, etudiant, examen, 14.5, "Note initiale");
            note.ajouterChangementNote(15.0, "Correction erreur calcul");

            ServiceNotes serviceNotes = new ServiceNotes(Arrays.asList(note));

            Instant momentTest = Instant.now().plusSeconds(60);
            double resultat = serviceNotes.getNoteExamen(examen, etudiant, momentTest);

            assertEquals(15.0, resultat, 0.01);
        }

        @Test
        void testGetNoteCours() {
            Enseignant enseignant = new Enseignant(1, "Dupont", "Pierre",
                    LocalDate.of(1980, 5, 15), "p.dupont@ecole.com", "0123456789", "Back-end");

            Tuteur tuteur = new Tuteur(1, "Martin", "Sophie",
                    LocalDate.of(1975, 3, 20), "s.martin@email.com", "0987654321", "Mère");

            Etudiant etudiant = new Etudiant(1, "Martin", "Jean",
                    LocalDate.of(2005, 8, 10), "j.martin@etudiant.com", "0112233445", "Groupe A", tuteur);

            Cours cours = new Cours(1, "PROG2", 6, enseignant);

            Examen examen1 = new Examen(1, "Examen 1 PROG2", cours,
                    LocalDateTime.of(2024, 6, 10, 9, 0), 2);
            Examen examen2 = new Examen(2, "Examen 2 PROG2", cours,
                    LocalDateTime.of(2024, 6, 20, 9, 0), 3);

            Note note1 = new Note(1, etudiant, examen1, 10.0, "Note examen 1");
            Note note2 = new Note(2, etudiant, examen2, 15.0, "Note examen 2");

            ServiceNotes serviceNotes = new ServiceNotes(Arrays.asList(note1, note2));

            Instant momentTest = Instant.now().plusSeconds(60);
            double resultat = serviceNotes.getNoteCours(cours, etudiant, momentTest);

            assertEquals(13.0, resultat, 0.01);
        }

        @Test
        void testGetNoteCoursAucunExamen() {
            Enseignant enseignant = new Enseignant(1, "Dupont", "Pierre",
                    LocalDate.of(1980, 5, 15), "p.dupont@ecole.com", "0123456789", "Back-end");

            Tuteur tuteur = new Tuteur(1, "Martin", "Sophie",
                    LocalDate.of(1975, 3, 20), "s.martin@email.com", "0987654321", "Mère");

            Etudiant etudiant = new Etudiant(1, "Martin", "Jean",
                    LocalDate.of(2005, 8, 10), "j.martin@etudiant.com", "0112233445", "Groupe A", tuteur);

            Cours cours = new Cours(1, "PROG3", 4, enseignant);

            ServiceNotes serviceNotes = new ServiceNotes(Arrays.asList());

            Instant momentTest = Instant.now();
            double resultat = serviceNotes.getNoteCours(cours, etudiant, momentTest);

            assertEquals(0.0, resultat, 0.01);
        }
    }
}