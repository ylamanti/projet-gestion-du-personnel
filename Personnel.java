/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author bourd
 */
public abstract class Personnel {
    protected int id;
    protected String nom;
    protected int echelon;
    private static int compteur = 0;

    public Personnel(String nom, int echelon) {
        this.id = ++compteur;
        this.nom = nom;
        this.echelon = echelon;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public int getEchelon() { return echelon; }
    public void setEchelon(int echelon) { this.echelon = echelon; }

    public abstract int calculerSalaire();

    protected String afficheSalaire() {
        return "Salaire : " + calculerSalaire();
    }

    @Override
    public String toString() {
        return "ID : " + id + "\nNom : " + nom + "\nEchelon : " + echelon;
    }
}
