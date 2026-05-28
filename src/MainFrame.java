import javax.swing.*;

public class MainFrame extends JFrame {
    private GestionnaireAnnonces gestionnaire = new GestionnaireAnnonces();
    private JPanel panneauCourant;

    public MainFrame() {
        setTitle("Gestionnaire d'annonces de voitures");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Charger les données sauvegardées
        try { gestionnaire.charger(); } catch (Exception e) { /* fichier absent = normal */ }

        afficherAccueil();
        setVisible(true);
    }

    public void afficherAccueil() {
        changerPanneau(new PanneauAccueil(this));
    }

    public void afficherConnexion() {
        changerPanneau(new PanneauConnexion(this, gestionnaire));
    }

    public void afficherInscription() {
        changerPanneau(new PanneauInscription(this, gestionnaire));
    }

    public void afficherAnnonces() {
        changerPanneau(new PanneauAnnonces(this, gestionnaire));
    }

    public void afficherAjoutAnnonce() {
        changerPanneau(new PanneauAjoutAnnonce(this, gestionnaire));
    }

    private void changerPanneau(JPanel nouveau) {
        setContentPane(nouveau);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}