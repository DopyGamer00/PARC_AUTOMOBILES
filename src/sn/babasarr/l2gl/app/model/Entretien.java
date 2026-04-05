package sn.babasarr.l2gl.app.model;

import java.time.LocalDate;

public class Entretien {
    private Vehicule vehicule;
    private LocalDate date;
    private int cout;
    private static final int TAXE_FIXE = 5000;
    
    public Entretien(Vehicule vehicule, LocalDate date, int cout) {
        this.vehicule = vehicule;
        this.date = date;
        this.cout = cout;
    }
    
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public int getCout() { return cout; }
    public void setCout(int cout) { this.cout = cout; }
    
    public int getCoutTotal() {
        return cout + TAXE_FIXE;
    }
    
    @Override
    public String toString() {
        return "Entretien{" +
                "vehicule=" + vehicule.getImmatriculation() +
                ", date=" + date +
                ", cout=" + cout +
                ", coutTotal=" + getCoutTotal() +
                '}';
    }
}