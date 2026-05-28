import java.awt.*;
import javax.swing.*;

public class PanneauAccueil extends JPanel {
    public PanneauAccueil(MainFrame frame) {
        setLayout(new GridLayout(4, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(80, 150, 80, 150));

        JLabel titre = new JLabel("🚗 Annonces de voitures", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 22));

        JButton btnConnexion   = new JButton("Se connecter");
        JButton btnInscription = new JButton("S'inscrire");
        JButton btnVoirAnnonces = new JButton("Voir les annonces");

        btnConnexion.addActionListener(e -> frame.afficherConnexion());
        btnInscription.addActionListener(e -> frame.afficherInscription());
        btnVoirAnnonces.addActionListener(e -> frame.afficherAnnonces());

        add(titre);
        add(btnVoirAnnonces);
        add(btnConnexion);
        add(btnInscription);
    }
}