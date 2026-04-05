package sn.babasarr.l2gl.app.model;

public class Conducteur {
    private String nom;
    private String prenom;
    private String numeroPermis;
    
    public Conducteur(String nom, String prenom, String numeroPermis) {
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
    }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getNumeroPermis() { return numeroPermis; }
    public void setNumeroPermis(String numeroPermis) { this.numeroPermis = numeroPermis; }
    
    @Override
    public String toString() {
        return "Conducteur{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", numeroPermis='" + numeroPermis + '\'' +
                '}';
    }
}