import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class PanneauAnnonces extends JPanel {
    public PanneauAnnonces(MainFrame frame, GestionnaireAnnonces g) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titre = new JLabel("Liste des annonces", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        add(titre, BorderLayout.NORTH);

        // Liste des annonces
        ArrayList<Annonce> annonces = g.getAnnonces();
        String[] data = new String[annonces.size()];
        for (int i = 0; i < annonces.size(); i++) {
            data[i] = annonces.get(i).toString();
        }
        JList<String> liste = new JList<>(data);
        add(new JScrollPane(liste), BorderLayout.CENTER);

        // Boutons du bas
        JPanel bas = new JPanel(new FlowLayout());

        if (g.getUtilisateurConnecte() != null) {
            JButton btnAjouter = new JButton("Ajouter une annonce");
            btnAjouter.addActionListener(e -> frame.afficherAjoutAnnonce());
            bas.add(btnAjouter);

            JButton btnSupprimer = new JButton("Supprimer");
            btnSupprimer.addActionListener(e -> {
                int idx = liste.getSelectedIndex();
                if (idx >= 0) {
                    g.supprimerAnnonce(idx);
                    try { g.sauvegarder(); } catch (Exception ex) { ex.printStackTrace(); }
                    frame.afficherAnnonces(); // refresh
                }
            });
            bas.add(btnSupprimer);

            JButton btnDeconnexion = new JButton("Se déconnecter");
            btnDeconnexion.addActionListener(e -> { g.deconnecter(); frame.afficherAccueil(); });
            bas.add(btnDeconnexion);
        }

        JButton btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> frame.afficherAccueil());
        bas.add(btnRetour);

        add(bas, BorderLayout.SOUTH);
    }
}