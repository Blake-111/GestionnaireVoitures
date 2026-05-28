import java.awt.*;
import javax.swing.*;

public class PanneauAjoutAnnonce extends JPanel {
    public PanneauAjoutAnnonce(MainFrame frame, GestionnaireAnnonces g) {
        setLayout(new GridLayout(7, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        JTextField marqueField      = new JTextField();
        JTextField modeleField      = new JTextField();
        JTextField anneeField       = new JTextField();
        JTextField prixField        = new JTextField();
        JTextField descriptionField = new JTextField();

        add(new JLabel("Marque :"));      add(marqueField);
        add(new JLabel("Modèle :"));      add(modeleField);
        add(new JLabel("Année :"));       add(anneeField);
        add(new JLabel("Prix (€) :"));    add(prixField);
        add(new JLabel("Description :")); add(descriptionField);

        JButton btnOk = new JButton("Publier");
        JButton btnRetour = new JButton("Retour");

        btnOk.addActionListener(e -> {
            try {
                Vehicule v = new Vehicule(
                    marqueField.getText(),
                    modeleField.getText(),
                    Integer.parseInt(anneeField.getText()),
                    Double.parseDouble(prixField.getText()),
                    descriptionField.getText()
                );
                g.ajouterAnnonce(v);
                g.sauvegarder();
                JOptionPane.showMessageDialog(this, "Annonce publiée !");
                frame.afficherAnnonces();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : vérifiez les champs", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRetour.addActionListener(e -> frame.afficherAnnonces());
        add(btnOk); add(btnRetour);
    }
}