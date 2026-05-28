import java.awt.*;
import javax.swing.*;

public class PanneauConnexion extends JPanel {
    public PanneauConnexion(MainFrame frame, GestionnaireAnnonces g) {
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(60, 80, 60, 80));

        JTextField emailField = new JTextField();
        JPasswordField mdpField = new JPasswordField();

        add(new JLabel("Email :")); add(emailField);
        add(new JLabel("Mot de passe :")); add(mdpField);

        JButton btnOk = new JButton("Se connecter");
        JButton btnRetour = new JButton("Retour");

        btnOk.addActionListener(e -> {
            boolean ok = g.connecter(emailField.getText(), new String(mdpField.getPassword()));
            if (ok) {
                JOptionPane.showMessageDialog(this, "Bienvenue " + g.getUtilisateurConnecte().getNom());
                frame.afficherAnnonces();
            } else {
                JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRetour.addActionListener(e -> frame.afficherAccueil());
        add(btnOk); add(btnRetour);
    }
}