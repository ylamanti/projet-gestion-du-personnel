/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author bourd
 */
public class Enseignant extends Personnel {
    private String domaine;
    private Directeur directeur;

    public Enseignant(String nom, int echelon, String domaine, Directeur directeur) {
        super(nom, echelon);
        this.domaine = domaine;
        this.directeur = directeur;

        if (directeur != null) {
            directeur.ajouterEnseignant(this);
        }
    }

    public String getDomaine() { return domaine; }
    public void setDomaine(String domaine) { this.domaine = domaine; }
    public Directeur getDirecteur() { return directeur; }
    public void setDirecteur(Directeur directeur) {
        if (this.directeur != null) {
            this.directeur.retirerEnseignant(this);
        }

        this.directeur = directeur;

        if (this.directeur != null) {
            this.directeur.ajouterEnseignant(this);
        }
    }

    @Override
    public int calculerSalaire() {
        return echelon * 800;
    }

    @Override
    public String toString() {
        String nomDirecteur = "Aucun";

        if (directeur != null) {
            nomDirecteur = directeur.getNom();
        }

        return "ENSEIGNANT\n" + super.toString() + "\nDomaine : " + domaine + "\n" + afficheSalaire() + "\nDirecteur : " + nomDirecteur;
    }
}
