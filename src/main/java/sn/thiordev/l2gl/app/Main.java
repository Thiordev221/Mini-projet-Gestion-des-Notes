package sn.thiordev.l2gl.app;


import sn.thiordev.l2gl.app.model.Etudiant;
import sn.thiordev.l2gl.app.model.Module;
import sn.thiordev.l2gl.app.model.Note;

public class Main {
    static void main() {
        System.out.println("TD2 OK - Java fonctionne");

        Module m1 = new Module("JAVA", "Programmation Java", 2.0);
        Etudiant e1 = new Etudiant("2026-001", "Awa");

        Note n1 = new Note(e1, m1, 17.5);

        System.out.println("Points = " + n1.points());

        System.out.println(e1);
        System.out.println(m1);
        System.out.println(n1);

        System.out.println("\nBILAN TD2:");
        System.out.println("Etudiants créés: " + Etudiant.getCompteur());
        System.out.println("Dernière note: " + n1.getValeur() + "/20");
        System.out.println("Points (coeff): " + n1.points());



    }
}
