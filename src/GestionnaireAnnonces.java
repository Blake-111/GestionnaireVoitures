import java.io.*;
import java.util.ArrayList;

public class GestionnaireAnnonces {
    private ArrayList<Annonce> annonces = new ArrayList<>();
    private ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
    private Utilisateur utilisateurConnecte = null;
    private static final String FICHIER = "annonces.ser";

    // Inscription
    public boolean inscrire(String nom, String email, String mdp) {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equals(email)) return false; // déjà existant
        }
        utilisateurs.add(new Utilisateur(nom, email, mdp));
        return true;
    }

    // Connexion
    public boolean connecter(String email, String mdp) {
        for (Utilisateur u : utilisateurs) {
            if (u.getEmail().equals(email) && u.getMotDePasse().equals(mdp)) {
                utilisateurConnecte = u;
                return true;
            }
        }
        return false;
    }

    public void deconnecter() { utilisateurConnecte = null; }

    public Utilisateur getUtilisateurConnecte() { return utilisateurConnecte; }

    // Ajouter une annonce
    public void ajouterAnnonce(Vehicule v) {
        annonces.add(new Annonce(v, utilisateurConnecte));
    }

    // Supprimer une annonce (par index)
    public void supprimerAnnonce(int index) {
        annonces.remove(index);
    }

    public ArrayList<Annonce> getAnnonces() { return annonces; }

    // Sérialisation — sauvegarder
    public void sauvegarder() throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FICHIER));
        oos.writeObject(annonces);
        oos.close();
    }

    // Désérialisation — charger
    @SuppressWarnings("unchecked")
    public void charger() throws IOException, ClassNotFoundException {
        File f = new File(FICHIER);
        if (!f.exists()) return;
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FICHIER));
        annonces = (ArrayList<Annonce>) ois.readObject();
        ois.close();
    }
}