package view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Utilisateur;
import services.UtilisateurService;

import java.io.IOException;

public class ConnexionController {

    @FXML
    private TextField champEmail;

    @FXML
    private PasswordField champMotDePasse;

    @FXML
    private Label message;

    @FXML
    private void seConnecter() throws IOException {
        String email = champEmail.getText();
        String motDePasse = champMotDePasse.getText();

        if (email.isEmpty() || motDePasse.isEmpty()) {
            message.setText("Veuillez remplir tous les champs.");
            return;
        }

        Utilisateur utilisateur = UtilisateurService.connecter(email, motDePasse);

        if (utilisateur == null) {
            message.setText("Email ou mot de passe incorrect.");
        } else {
            allerAccueil();
        }
    }

    // Passage à l'écran d'accueil après une connexion réussie
    private void allerAccueil() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("accueil.fxml"));
        Stage stage = (Stage) champEmail.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    // Passage à l'écran d'inscription
    @FXML
    private void allerInscription() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("inscription.fxml"));
        champEmail.getScene().setRoot(root);
    }
}
