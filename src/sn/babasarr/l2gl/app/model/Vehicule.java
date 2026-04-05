package sn.babasarr.l2gl.app.model;

import java.util.Objects;

public class Vehicule {
    private String immatriculation;
    private String marque;
    private String modele;
    private int annee;
    private int kilometrage;
    private boolean enPanne;
    private boolean enRevision;
    private boolean enLocation;
    
    public Vehicule(String immatriculation, String marque, String modele, int annee, int kilometrage) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.kilometrage = kilometrage;
        this.enPanne = false;
        this.enRevision = false;
        this.enLocation = false;
    }
    
    
    public String getImmatriculation() { return immatriculation; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public int getAnnee() { return annee; }
    public int getKilometrage() { return kilometrage; }
    public boolean isEnPanne() { return enPanne; }
    public boolean isEnRevision() { return enRevision; }
    public boolean isEnLocation() { return enLocation; }
    
   
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }
    public void setMarque(String marque) { this.marque = marque; }
    public void setModele(String modele) { this.modele = modele; }
    public void setAnnee(int annee) { this.annee = annee; }
    public void setKilometrage(int kilometrage) { this.kilometrage = kilometrage; }
    public void setEnPanne(boolean enPanne) { this.enPanne = enPanne; }
    public void setEnRevision(boolean enRevision) { this.enRevision = enRevision; }
    public void setEnLocation(boolean enLocation) { this.enLocation = enLocation; }
    
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        return Objects.equals(immatriculation, vehicule.immatriculation);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }
    
    @Override
    public String toString() {
        return "Vehicule{" +
                "immatriculation='" + immatriculation + '\'' +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", annee=" + annee +
                ", kilometrage=" + kilometrage +
                '}';
    }
}