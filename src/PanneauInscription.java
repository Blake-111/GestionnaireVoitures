import java.awt.*;
import javax.swing.*;

public class PanneauInscription extends JPanel {
    public PanneauInscription(MainFrame frame, GestionnaireAnnonces g) {
        setLayout(new GridLayout(5, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(60, 80, 60, 80));

        JTextField nomField   = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField mdpField = new JPasswordField();

        add(new JLabel("Nom :"));         add(nomField);
        add(new JLabel("Email :"));       add(emailField);
        add(new JLabel("Mot de passe :")); add(mdpField);

        JButton btnOk = new JButton("S'inscrire");
        JButton btnRetour = new JButton("Retour");

        btnOk.addActionListener(e -> {
            boolean ok = g.inscrire(nomField.getText(), emailField.getText(), new String(mdpField.getPassword()));
            if (ok) {
                JOptionPane.showMessageDialog(this, "Inscription réussie !");
                frame.afficherConnexion();
            } else {
                JOptionPane.showMessageDialog(this, "Email déjà utilisé", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRetour.addActionListener(e -> frame.afficherAccueil());
        add(btnOk); add(btnRetour);
    }
}