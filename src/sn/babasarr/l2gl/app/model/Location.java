package sn.babasarr.l2gl.app.model;

import java.time.LocalDate;

public class Location {
    private Vehicule vehicule;
    private Conducteur conducteur;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    
    public Location(Vehicule vehicule, Conducteur conducteur, LocalDate dateDebut) {
        this.vehicule = vehicule;
        this.conducteur = conducteur;
        this.dateDebut = dateDebut;
        this.dateFin = null;
        this.vehicule.setEnLocation(true);
    }
    
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    
    public Conducteur getConducteur() { return conducteur; }
    public void setConducteur(Conducteur conducteur) { this.conducteur = conducteur; }
    
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    
    public void terminerLocation(LocalDate dateFin) {
        this.dateFin = dateFin;
        this.vehicule.setEnLocation(false);
    }
    
    public boolean estEnCours() {
        return dateFin == null;
    }
    
    @Override
    public String toString() {
        return "Location{" +
                "vehicule=" + vehicule.getImmatriculation() +
                ", conducteur=" + conducteur.getNom() +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + (dateFin != null ? dateFin : "En cours") +
                '}';
    }
}