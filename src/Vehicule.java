import java.io.Serializable;

public class Vehicule implements Serializable {
    private String marque;
    private String modele;
    private int annee;
    private double prix;
    private String description;

    public Vehicule(String marque, String modele, int annee, double prix, String description) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.prix = prix;
        this.description = description;
    }

    // Getters
    public String getMarque()      { return marque; }
    public String getModele()      { return modele; }
    public int getAnnee()          { return annee; }
    public double getPrix()        { return prix; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return marque + " " + modele + " (" + annee + ") - " + prix + "€";
    }
}