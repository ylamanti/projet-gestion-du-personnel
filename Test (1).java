/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author bourd
 */
import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        Directeur directeur = new Directeur("M. Bourdon", 5);
        Enseignant enseignant1 = new Enseignant("Jimmy", 3, "Informatique", directeur);
        Enseignant enseignant2 = new Enseignant("Yasmine", 4, "Mathematiques", directeur);
        ArrayList<Personnel> personnel = new ArrayList<Personnel>();
        personnel.add(directeur);
        personnel.add(enseignant1);
        personnel.add(enseignant2);
        for (Personnel p : personnel) {
            System.out.println("------------------------------");
            System.out.println(p.toString());
        }
    }
}
