package sn.babasarr.l2gl.app.service;
public class Test {
    private String immatriculation;
    private String marque;
    private String modele;
    private int annee;
    private int kilometrage;
    private boolean enPanne;
    private boolean enRevision;
    private boolean enLocation;
    
    // Constructeur
    public Test(String immatriculation, String marque, String modele, int annee, int kilometrage) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.enPanne = false;
        this.enRevision = false;
        this.enLocation = false;
    }
    
    // Methode 1 : Verifier si disponible
    public boolean estDisponible() {
        return !enLocation && !enPanne && !enRevision;
    }
    
    // Methode 2 : Verifier si en panne
    public boolean estEnPanne() {
        return enPanne;
    }
    
    // Methode 3 : Verifier si km > seuil
    public boolean kmDepasseSeuil(int seuil) {
        return kilometrage > seuil;
    }
    
    // Methode 4 : Verifier si a reviser
    public boolean aReviser(int seuilKm, int seuilAnnee) {
        return (kilometrage > seuilKm) || (annee < seuilAnnee);
    }
    
    // Methode 5 : Resume du vehicule
    public String getResume() {
        return immatriculation + " - " + marque + " " + modele + " (" + annee + ") - " + kilometrage + " km";
    }
    
    // Methode 6 : Extraire immatriculation
    public String getImmatriculation() {
        return immatriculation;
    }
    
    // Methode 7 : Calculer age
    public int getAge(int anneeCourante) {
        return anneeCourante - annee;
    }
    
    // Methode 8 : Marquer en revision
    public void marquerRevision() {
        this.enRevision = true;
    }
    
    // Methode 9 : Augmenter kilometrage
    public void augmenterKm(int km) {
        this.kilometrage += km;
    }
    
    // Methode 10 : Terminer location
    public void terminerLocation() {
        this.enLocation = false;
    }
    
    // Getters et setters pour le reste...
}
