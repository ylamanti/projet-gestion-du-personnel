/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author bourd
 */
import java.util.ArrayList;

public class Directeur extends Personnel {
    private ArrayList<Enseignant> enseignants;

    public Directeur(String nom, int echelon) {
        super(nom, echelon);
        enseignants = new ArrayList<Enseignant>();
    }

    public ArrayList<Enseignant> getEnseignant() { return enseignants; }

    public void ajouterEnseignant(Enseignant enseignant) {
        if (!enseignants.contains(enseignant)) {
            enseignants.add(enseignant);
        }
    }

    public void retirerEnseignant(Enseignant enseignant) {
        enseignants.remove(enseignant);
    }

    @Override
    public int calculerSalaire() {
        return echelon * 900;
    }

    @Override
    public String toString() {
        String resultat = "DIRECTEUR\n" + super.toString() + "\n" + afficheSalaire() + "\nEnseignants geres :";
        if (enseignants.isEmpty()) {
            resultat += "\nAucun enseignant";
        } else {
            for (Enseignant e : enseignants) {
                resultat += "\n- " + e.getNom();
            }
        }
        return resultat;
    }
}
