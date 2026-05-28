import java.io.Serializable;

public class Annonce implements Serializable {
    private Vehicule vehicule;
    private Utilisateur vendeur;

    public Annonce(Vehicule vehicule, Utilisateur vendeur) {
        this.vehicule = vehicule;
        this.vendeur = vendeur;
    }

    public Vehicule getVehicule()      { return vehicule; }
    public Utilisateur getVendeur()    { return vendeur; }

    @Override
    public String toString() {
        return vehicule.toString() + " | Vendeur: " + vendeur.getNom();
    }
}