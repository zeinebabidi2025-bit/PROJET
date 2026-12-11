package view;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import models.Donateur;
import services.UtilisateurService;
import java.io.IOException;

public class InscriptionController {
    @FXML
    private TextField champNom;

    @FXML
    private TextField champPrenom;

    @FXML
    private TextField champEmail;

    @FXML
    private PasswordField champMotDePasse;

    @FXML
    private PasswordField champConfirmation;

    @FXML
    private Label message;

    // Appelée quand on clique sur "S'inscrire"
    @FXML
    private void sInscrire() {
        String nom = champNom.getText();
        String prenom = champPrenom.getText();
        String email = champEmail.getText();
        String motDePasse = champMotDePasse.getText();
        String confirmation = champConfirmation.getText();

        // Vérifications avant de créer le compte
        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || motDePasse.isEmpty()) {
            afficherErreur("Veuillez remplir tous les champs.");
            return;
        }
        if (!email.contains("@")) {
            afficherErreur("L'adresse email n'est pas valide.");
            return;
        }
        if (!motDePasse.equals(confirmation)) {
            afficherErreur("Les mots de passe ne correspondent pas.");
            return;
        }

        // Création du donateur et inscription
        Donateur donateur = new Donateur(nom, prenom, email, motDePasse);
        if (UtilisateurService.inscrire(donateur)) {
            message.setStyle("-fx-text-fill: green;");
            message.setText("Compte créé ! Vous pouvez vous connecter.");
        } else {
            afficherErreur("Cet email est déjà utilisé.");
        }
    }

    // Retour à l'écran de connexion
    @FXML
    private void allerConnexion() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("connexion.fxml"));
        champNom.getScene().setRoot(root);
    }
    // Affiche un message d'erreur en rouge
    private void afficherErreur(String texte) {
        message.setStyle("-fx-text-fill: red;");
        message.setText(texte);
    }




}
