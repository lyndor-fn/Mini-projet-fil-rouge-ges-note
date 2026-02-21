package sn.lindor.l2gl.app;

import sn.lindor.l2gl.model.Etudiant;
import sn.lindor.l2gl.model.Module;
import sn.lindor.l2gl.model.Note;

public class Main {
    public static void main(String[] args) {

        System.out.println("TD2 OK - Java fonctionne");

        try {

            Etudiant e1 = new Etudiant("2026-001", "Awa");
            Etudiant e2 = new Etudiant("2026-002");

            Module m1 = new Module("JAVA", "Programmation Java", 2.0);
            Module m2 = new Module("WEB", "Developpement Web");

            Note n1 = new Note(e1, m1, 17.5);

            System.out.println(e1);
            System.out.println(e2);
            System.out.println(m1);
            System.out.println(m2);
            System.out.println(n1);

            System.out.println("Points: " + n1.points());

            // Test invalide
            Note n2 = new Note(e1, m1, 25);

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur: " + e.getMessage());
        }

        System.out.println("BILAN TD2:");
        System.out.println("Etudiants créés: " + Etudiant.getCompteur());
    }
}